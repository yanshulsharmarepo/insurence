package com.example.hospitals;

public class ClaimRequest {
    private String token;
    private String policy_number;
    private int insurence_company_id;
    private long user_id;

    public ClaimRequest(String token, String policy_number, int insurence_company_id, long user_id) {
        this.token = token;
        this.policy_number = policy_number;
        this.insurence_company_id = insurence_company_id;
        this.user_id = user_id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public int getInsurence_company_id() {
        return insurence_company_id;
    }

    public void setInsurence_company_id(int insurence_company_id) {
        this.insurence_company_id = insurence_company_id;
    }

    public String getPolicy_number() {
        return policy_number;
    }

    public void setPolicy_number(String policy_number) {
        this.policy_number = policy_number;
    }

    public long getUser_id() {
        return user_id;
    }

    public void setUser_id(long user_id) {
        this.user_id = user_id;
    }

    // Getters and setters
}