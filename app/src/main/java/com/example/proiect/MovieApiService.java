package com.example.proiect;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface MovieApiService {
    @GET("/")
    Call<List<Movie>> getTop100Movies();
}
