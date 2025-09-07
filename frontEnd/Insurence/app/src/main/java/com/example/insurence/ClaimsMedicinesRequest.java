package com.example.insurence;

public class ClaimsMedicinesRequest {
    private String token;  // Authentication token
    private int claimsId;  // The claim ID for which medicines are requested

    // Constructor, getters, and setters

    public ClaimsMedicinesRequest(String token, int claimsId) {
        this.token = token;
        this.claimsId = claimsId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public int getClaimsId() {
        return claimsId;
    }

    public void setClaimsId(int claimsId) {
        this.claimsId = claimsId;
    }
}
