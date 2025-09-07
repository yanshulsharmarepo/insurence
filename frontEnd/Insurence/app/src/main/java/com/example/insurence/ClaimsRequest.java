package com.example.insurence;

public class ClaimsRequest {
    private String token;  // Authentication token (JWT)

    // Constructor, getters, and setters

    public ClaimsRequest(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
