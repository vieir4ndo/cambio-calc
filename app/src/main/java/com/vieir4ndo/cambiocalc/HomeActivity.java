package com.vieir4ndo.cambiocalc;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.firebase.ui.auth.AuthUI;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.vieir4ndo.cambiocalc.models.Cambio;
import com.vieir4ndo.cambiocalc.models.CambioItemResponse;
import com.vieir4ndo.cambiocalc.models.CambioResponse;
import com.vieir4ndo.cambiocalc.models.CambioViewModel;
import com.vieir4ndo.cambiocalc.services.CambioRESTAPIService;

import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class HomeActivity extends AppCompatActivity {
    public final static String LOG_TAG = "Vieir4ndo";
    public static final String API_BASE_URL = "https://economia.awesomeapi.com.br/json/";
    public static final String FIREBASE_DB_URL = "https://cambio-calc-default-rtdb.europe-west1.firebasedatabase.app";
    private CambioRESTAPIService apiService;
    CambioViewModel cambioViewModel;
    private DatabaseReference mDatabase;
    private List<Cambio> mCachedCambios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(API_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(CambioRESTAPIService.class);

        cambioViewModel = new ViewModelProvider(this).get(CambioViewModel.class);
        cambioViewModel.getAllCambios().observe(this, cambios -> mCachedCambios = cambios);

        mDatabase = FirebaseDatabase.getInstance(FIREBASE_DB_URL).getReference();
    }

    public void onSignOutClick() {
        AuthUI.getInstance()
                .signOut(this);
        finish();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        getMenuInflater().inflate(R.menu.opciones_menu, menu);
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.opcUpdateData) {
            updateData();
            return true;
        }

        if (item.getItemId() == R.id.opcLogout) {
            onSignOutClick();
            return true;
        }

        if (item.getItemId() == R.id.opcConsultCloudData) {
            Intent intent = new Intent(this, CambioActivity.class);
            startActivity(intent);
            return true;
        }

        return true;
    }

    public void calculateCambio(View v) {
        Spinner spFromCurrency = findViewById(R.id.spinnerFrom);
        Spinner spToCurrency = findViewById(R.id.spinnerTo);
        EditText etTargetValue = findViewById(R.id.etTargetValue);
        EditText etTaxes = findViewById(R.id.etTaxes);
        TextView tvCurrentTax = findViewById(R.id.tvCurrentTax);
        TextView tvExchangedValue = findViewById(R.id.tvExchangedValue);
        TextView tvTotalTaxes = findViewById(R.id.tvTotalTaxes);

        String[] currencyCodes = getResources().getStringArray(R.array.currency_codes);

        String fromCurrency = currencyCodes[spFromCurrency.getSelectedItemPosition()];
        String toCurrency = currencyCodes[spToCurrency.getSelectedItemPosition()];

        if (Objects.equals(fromCurrency, toCurrency)) {
            Toast.makeText(this, R.string.toastCurrenciesCannotBeTheSame, Toast.LENGTH_SHORT).show();
            return;
        }

        if (etTargetValue.getText().toString().isEmpty()) {
            Toast.makeText(this, R.string.toastTargetValueCannotBeEmpty, Toast.LENGTH_SHORT).show();
            return;
        }

        if (mCachedCambios == null || mCachedCambios.isEmpty()) {
            Toast.makeText(this, R.string.toastNoExchangeDataAvailable, Toast.LENGTH_SHORT).show();
            return;
        }

        double targetValue = Double.parseDouble(etTargetValue.getText().toString());
        double taxes = etTaxes.getText().toString().isEmpty() ? 0.0 : Double.parseDouble(etTaxes.getText().toString());

        mCachedCambios.stream()
                .filter(cambio -> cambio.getFromCurrency().equals(fromCurrency) && cambio.getToCurrency().equals(toCurrency))
                .findFirst()
                .ifPresentOrElse(cambio -> {
                    double rate = cambio.getRate();
                    double result = targetValue * rate * (1 - taxes / 100);
                    double totalTaxes = targetValue * rate * (taxes / 100);
                    tvCurrentTax.setText(String.format(getString(R.string.tvCurrentExchangeRate), fromCurrency, rate, toCurrency));
                    tvExchangedValue.setText(String.format(getString(R.string.tvExchangedValue), result, toCurrency));
                    tvTotalTaxes.setText(String.format(getString(R.string.tvTotalInTaxes), totalTaxes, toCurrency));
                }, () -> {
                    Toast.makeText(this, R.string.toastCurrencyNotFoundForOperation, Toast.LENGTH_SHORT).show();
                });
    }

    private void updateData(){

        cambioViewModel.deleteAll();

        Call<CambioResponse> call_async = apiService.getCambio();

        call_async.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<CambioResponse> call, Response<CambioResponse> response) {
                CambioResponse cambioResponse = response.body();
                if (cambioResponse != null) {
                    Log.i(LOG_TAG, cambioResponse.toString());
                    saveCambio(cambioResponse.getUSDBRL());
                    saveCambio(cambioResponse.getUSDEUR());
                    saveCambio(cambioResponse.getUSDGBP());

                    saveCambio(cambioResponse.getBRLUSD());
                    saveCambio(cambioResponse.getBRLEUR());
                    saveCambio(cambioResponse.getBRLGBP());

                    saveCambio(cambioResponse.getEURUSD());
                    saveCambio(cambioResponse.getEURBRL());
                    saveCambio(cambioResponse.getEURGBP());

                    saveCambio(cambioResponse.getGBPEUR());
                    saveCambio(cambioResponse.getGBPUSD());
                    saveCambio(cambioResponse.getGBPBRL());

                    Toast.makeText(HomeActivity.this, R.string.toastDataHasBeenUpdated, Toast.LENGTH_SHORT).show();
                } else {
                    Log.i(LOG_TAG, getString(R.string.logNoDataRetrievedFromRequest));
                }
            }

            @Override
            public void onFailure(Call<CambioResponse> call, Throwable t) {
                Log.e(LOG_TAG, t.getMessage(), t);
            }
        });
    }

    private void saveCambio(CambioItemResponse itemResponse) {
        if (itemResponse == null) return;
        Cambio cambio = Cambio.fromCambioItemResponse(itemResponse);
        var uid = cambioViewModel.insert(cambio);
        cambio.setUid(uid);
        mDatabase.child("cambios").push().setValue(cambio);
    }
}