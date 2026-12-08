package com.example.retrofit;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

/**
 * Interfejs opisujacy endpointy sieciowe obslugiwane przez Retrofit.
 */
public interface ApiService {

    /**
     * Pobiera liste zadan ze wskazanego zasobu JSON.
     * Sciezka w adnotacji GET laczy sie z adresem bazowym baseUrl.
     *
     * @return obiekt wywolania Retrofit z lista zadan
     */
    @GET("tasks.json")
    Call<List<Task>> getTasks();
}