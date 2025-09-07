package com.example.insurence;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    @POST("/register_insurence_user")
    Call<ResponseBody> registerInsuranceUser(@Body InsuranceUser user);

    @POST("/login_insurance_user")
    Call<LoginResponse> loginInsuranceUser(@Body LoginRequest request);

    @POST("/approve_medicine_by")
    Call<ResponseBody> approveMedicine(@Body MedicineApproval approval);

    @POST("/get_all_claims_insurence")
    Call<ClaimsResponse> getAllClaimsInsurance(@Body ClaimsRequest request);

    @POST("/get_all_claims_medicines_insurence")
    Call<ClaimsMedicinesResponse> getAllClaimsMedicinesInsurance(@Body ClaimsMedicinesRequest request);
}