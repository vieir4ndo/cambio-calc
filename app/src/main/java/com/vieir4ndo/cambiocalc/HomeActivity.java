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

import com.firebase.ui.auth.AuthUI;
import com.vieir4ndo.cambiocalc.models.Cambio;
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
            return true;
        }

        if (item.getItemId() == R.id.opcLogout) {
            onSignOutClick();
            return true;
        }

        return true;
    }

    public void getCambio(View v) {
        Call<Cambio> call_async = apiService.getCambio();

        call_async.enqueue(new Callback<Cambio>() {
            @Override
            public void onResponse(Call<Cambio> call, Response<Cambio> response) {
                Cambio cambio = response.body();
                if (cambio != null) {
                    Log.i(LOG_TAG, cambio.toString());
                } else {
                    Log.i(LOG_TAG, "ERROR: No se ha recibido ningún dato de cambio.");
                }
            }

            @Override
            public void onFailure(Call<Cambio> call, Throwable t) {
                Log.e(LOG_TAG, t.getMessage(), t);
            }
        });
    }
}