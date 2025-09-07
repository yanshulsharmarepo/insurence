package com.example.insurenceuser;

public class Claim {
    private String claim_status;
    private String hospitalName;
    private int hospital_users_id;
    private String insurenceCompanyName;
    private String policy_number;
    private String userName;

    // Getters and setters
    public String getClaim_status() {
        return claim_status;
    }

    public void setClaim_status(String claim_status) {
        this.claim_status = claim_status;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public int getHospital_users_id() {
        return hospital_users_id;
    }

    public void setHospital_users_id(int hospital_users_id) {
        this.hospital_users_id = hospital_users_id;
    }

    public String getInsurenceCompanyName() {
        return insurenceCompanyName;
    }

    public void setInsurenceCompanyName(String insurenceCompanyName) {
        this.insurenceCompanyName = insurenceCompanyName;
    }

    public String getPolicy_number() {
        return policy_number;
    }

    public void setPolicy_number(String policy_number) {
        this.policy_number = policy_number;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
