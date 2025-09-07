package com.example.hospitals;

public class LoginResponse {
    private boolean success;
    private String token;
    private String hospital_id;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }


    public boolean isSuccess() {
        return this.success;
    }

    public String getHospital_id() {
        return hospital_id;
    }

    public void setHospital_id(String hospital_id) {
        this.hospital_id = hospital_id;
    }
}