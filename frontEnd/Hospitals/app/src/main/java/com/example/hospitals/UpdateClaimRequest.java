package com.example.hospitals;

public class UpdateClaimRequest {
    private String token;
    private int id;
    private String status;

    UpdateClaimRequest(String token, int id, String status){
        this.token = token;
        this.id = id;
        this.status = status;
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
