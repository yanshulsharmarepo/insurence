package com.example.insurenceuser;

import java.util.List;

public class ClaimsResponse {
    private List<Claim> claims;
    private String message;
    private boolean success;

    // Getters and setters
    public List<Claim> getClaims() {
        return claims;
    }

    public void setClaims(List<Claim> claims) {
        this.claims = claims;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
