package com.example.insurenceuser;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitInstance {
    private static final String BASE_URL = "http://iiitg.yanshulsharma.com";  // Your API base URL
//    private static final String BASE_URL = "http://13.200.84.57/";

    public static ApiService getApiService() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())  // Gson for parsing JSON
                .build();

        return retrofit.create(ApiService.class);  // Creating the ApiService instance
    }
}