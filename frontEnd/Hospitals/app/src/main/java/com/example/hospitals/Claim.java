package com.example.hospitals;

public class Claim {
    private int claimsId;
    private String claimStatus;
    private String hospitalName;
    private int hospitalId;
    private int hospitalUsersId;

    public Claim(int claimsId, String claimStatus, String hospitalName, int hospitalId, int hospitalUsersId) {
        this.claimsId = claimsId;
        this.claimStatus = claimStatus;
        this.hospitalName = hospitalName;
        this.hospitalId = hospitalId;
        this.hospitalUsersId = hospitalUsersId;
    }

    // Getters and setters
    public int getClaimsId() {
        return claimsId;
    }

    public void setClaimsId(int claimsId) {
        this.claimsId = claimsId;
    }

    public String getClaimStatus() {
        return claimStatus;
    }

    public void setClaimStatus(String claimStatus) {
        this.claimStatus = claimStatus;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public int getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(int hospitalId) {
        this.hospitalId = hospitalId;
    }

    public int getHospitalUsersId() {
        return hospitalUsersId;
    }

    public void setHospitalUsersId(int hospitalUsersId) {
        this.hospitalUsersId = hospitalUsersId;
    }
}

