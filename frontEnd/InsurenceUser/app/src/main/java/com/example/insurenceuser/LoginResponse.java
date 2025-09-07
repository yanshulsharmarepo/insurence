package com.example.insurenceuser;

public class LoginResponse {
    private String token;
    private boolean success;

    public LoginResponse(String s, boolean b) {
        this.token = s;
        this.success = b;

    }

    // Getters and setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
