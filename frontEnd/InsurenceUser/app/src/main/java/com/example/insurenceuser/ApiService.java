package com.example.insurenceuser;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    @POST("/register_user")
    Call<RegisterResponse> registerUser(@Body User user);

    @POST("/login_user")
    Call<LoginResponse> loginUser(@Body User user);

    @POST("/all_users_claims")
    Call<ClaimsResponse> getUserClaims(@Body Token token);
}