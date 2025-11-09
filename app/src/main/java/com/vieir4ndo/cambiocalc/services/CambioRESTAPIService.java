package com.vieir4ndo.cambiocalc.services;

import com.vieir4ndo.cambiocalc.models.CambioResponse;

import retrofit2.Call;
import retrofit2.http.GET;

public interface CambioRESTAPIService {
    @GET("last/USD-BRL,USD-EUR,USD-GBP,BRL-USD,BRL-EUR,BRL-GBP,EUR-USD,EUR-BRL,EUR-GBP,GBP-USD,GBP-BRL,GBP-EUR")
    Call<CambioResponse> getCambio();
}
