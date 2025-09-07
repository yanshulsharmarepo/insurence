package com.example.insurence;

class Claim {
    private int claimsId;
    private int hospitalId;
    private String hospitalName;
    private String claimStatus;

    public int getClaimsId() {
        return claimsId;
    }

    public void setClaimsId(int claimsId) {
        this.claimsId = claimsId;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getClaimStatus() {
        return claimStatus;
    }

    public void setClaimStatus(String claimStatus) {
        this.claimStatus = claimStatus;
    }

    public int getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(int hospitalId) {
        this.hospitalId = hospitalId;
    }

    // Getters and setters
}