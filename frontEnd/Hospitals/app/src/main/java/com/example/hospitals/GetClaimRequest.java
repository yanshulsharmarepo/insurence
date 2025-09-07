package com.example.hospitals;

public class GetClaimRequest {
    private String token;

    private int claimsId;

    public GetClaimRequest(String token, int claimsId) {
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