package com.example.preullum;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface PreusService {

    String BASE_URL = "https://apidatos.ree.es/";
    String API_ROUTE = "es/datos/mercados/precios-mercados-tiempo-real";

    @GET(API_ROUTE)
    Call<PreusResponse> getPreus(@Query("start_date") String startDate,
                                 @Query("end_date") String endDate,
                                 @Query("time_trunc") String timeTrunc);
}