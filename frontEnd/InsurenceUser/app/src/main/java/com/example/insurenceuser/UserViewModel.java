package com.example.insurenceuser;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserViewModel extends ViewModel {

    private MutableLiveData<RegisterResponse> registerResponse = new MutableLiveData<>();
    private MutableLiveData<LoginResponse> loginResponse = new MutableLiveData<>();
    private MutableLiveData<ClaimsResponse> claimsResponse = new MutableLiveData<>();

    public LiveData<RegisterResponse> getRegisterResponse() {
        return registerResponse;
    }

    public LiveData<LoginResponse> getLoginResponse() {
        return loginResponse;
    }

    public LiveData<ClaimsResponse> getClaimsResponse() {
        return claimsResponse;
    }

    public void registerUser(User user) {
        RetrofitInstance.getApiService().registerUser(user).enqueue(new Callback<RegisterResponse>() {
            @Override
            public void onResponse(Call<RegisterResponse> call, Response<RegisterResponse> response) {
                registerResponse.setValue(response.body());
            }

            @Override
            public void onFailure(Call<RegisterResponse> call, Throwable t) {
                registerResponse.setValue(new RegisterResponse("Failed", false));
            }
        });
    }

    private final ApiService apiService;

    public UserViewModel() {
        apiService = RetrofitInstance.getApiService();  // Get the API service instance
    }

    public void loginUser(User user) {
        Call<LoginResponse> call = apiService.loginUser(user);

        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful()) {
                    // Handle the response
                    LoginResponse responseBody = response.body();
                    System.out.println("responseBody"+responseBody.toString());
                    loginResponse.setValue(response.body());

                } else {
                    System.out.println("responseBody"+response.code());
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                // Handle failure
                System.out.println("responseBodyonFailure"+t.getMessage());
            }
        });
    }
    public void getUserClaims(String token) {
        Token tokenBody = new Token(token);
        RetrofitInstance.getApiService().getUserClaims(tokenBody).enqueue(new Callback<ClaimsResponse>() {
            @Override
            public void onResponse(Call<ClaimsResponse> call, Response<ClaimsResponse> response) {
                claimsResponse.setValue(response.body());
            }

            @Override
            public void onFailure(Call<ClaimsResponse> call, Throwable t) {
                claimsResponse.setValue(new ClaimsResponse());
            }
        });
    }
}
