package com.vieir4ndo.cambiocalc;

import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.firebase.ui.auth.AuthUI;
import com.vieir4ndo.cambiocalc.models.Cambio;
import com.vieir4ndo.cambiocalc.models.CambioResponse;
import com.vieir4ndo.cambiocalc.models.CambioViewModel;
import com.vieir4ndo.cambiocalc.services.CambioRESTAPIService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class HomeActivity extends AppCompatActivity {
    public final static String LOG_TAG = "Vieir4ndo";
    public static final String API_BASE_URL = "https://economia.awesomeapi.com.br/json/";
    private CambioRESTAPIService apiService;
    CambioViewModel cambioViewModel;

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
    }

    public void onSignOutClick() {
        Log.i(LOG_TAG, "onSignOutClick()");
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

        return true;
    }

    public void getCambio(View v) {

    }

    private void updateData(){

        cambioViewModel.deleteAll();

        Call<CambioResponse> call_async = apiService.getCambio();

        call_async.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<CambioResponse> call, Response<CambioResponse> response) {
                CambioResponse cambio = response.body();
                if (cambio != null) {
                    Log.i(LOG_TAG, cambio.toString());
                    cambioViewModel.insert(Cambio.fromCambioItemResponse(cambio.getUSDBRL()));
                    cambioViewModel.insert(Cambio.fromCambioItemResponse(cambio.getUSDEUR()));
                    cambioViewModel.insert(Cambio.fromCambioItemResponse(cambio.getUSDGBP()));
                    cambioViewModel.insert(Cambio.fromCambioItemResponse(cambio.getBRLUSD()));
                    cambioViewModel.insert(Cambio.fromCambioItemResponse(cambio.getBRLEUR()));
                    cambioViewModel.insert(Cambio.fromCambioItemResponse(cambio.getBRLGBP()));
                    cambioViewModel.insert(Cambio.fromCambioItemResponse(cambio.getEURUSD()));
                    cambioViewModel.insert(Cambio.fromCambioItemResponse(cambio.getEURBRL()));
                    cambioViewModel.insert(Cambio.fromCambioItemResponse(cambio.getEURGBP()));
                    cambioViewModel.insert(Cambio.fromCambioItemResponse(cambio.getGBPEUR()));
                    cambioViewModel.insert(Cambio.fromCambioItemResponse(cambio.getGBPUSD()));
                    cambioViewModel.insert(Cambio.fromCambioItemResponse(cambio.getGBPBRL()));
                } else {
                    Log.i(LOG_TAG, "ERROR: No se ha recibido ningún dato de cambio.");
                }
            }

            @Override
            public void onFailure(Call<CambioResponse> call, Throwable t) {
                Log.e(LOG_TAG, t.getMessage(), t);
            }
        });
    }
}