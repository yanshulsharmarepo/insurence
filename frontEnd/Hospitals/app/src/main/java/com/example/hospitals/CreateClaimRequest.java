package com.example.hospitals;

public class CreateClaimRequest {
    private String token;
    private String policy_number;
    private int user_id;

    public CreateClaimRequest(String token, String policy_number, int insurance_company_id, int user_id) {
        this.token = token;
        this.policy_number = policy_number;
        this.user_id = user_id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getPolicy_number() {
        return policy_number;
    }

    public void setPolicy_number(String policy_number) {
        this.policy_number = policy_number;
    }
}