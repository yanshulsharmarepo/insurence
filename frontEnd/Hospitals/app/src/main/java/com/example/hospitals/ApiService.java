package com.example.hospitals;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {
    @POST("login_hospital_user")
    Call<LoginResponse> loginUser(@Body LoginRequest loginRequest);

//    @POST("create_claim")
//    Call<CreateClaimResponse> createClaim(@Body CreateClaimRequest createClaimRequest);

    @POST("get_all_claims_hospitals")
    Call<GetClaimsResponse> getClaims(@Body TokenRequest tokenRequest);

    @POST("get_all_claims_medicines_hospitals")
    Call<ClaimMedicineResponse> getClaimsMedicine(@Body GetClaimRequest tokenRequest);

    @POST("add_medicine")
    Call<AddMedicineResponse> addMedicine(@Body AddMedicineRequest addMedicineRequest);

    @GET("searchMedicines")
    Call<List<Medicine>> searchMedicines(@Query("search") String query);

    @POST("update_medicine")
    Call<UpdateMedicineResponse> updateMedicine(@Body UpdateMedicineRequest updateMedicineRequest);

    @POST("/create_claim")
    Call<ClaimResponse> createClaim(@Body ClaimRequest claimRequest);

    @GET("searchInsuranceCompanies")
    Call<List<Insurence>> searchInsuranceCompanies(@Query("search") String query);

    @POST("update_claimns")
    Call<UpdateResponseMessage> update_claimns(@Body UpdateClaimRequest UpdateClaimRequest);
}