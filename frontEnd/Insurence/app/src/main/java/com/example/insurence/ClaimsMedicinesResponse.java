package com.example.insurence;

import java.util.List;

public class ClaimsMedicinesResponse {
    private List<ClaimMedicine> claims;  // List of claims with associated medicines
    private boolean success;  // Whether the request was successful or not

    // Constructor, getters, and setters

    public ClaimsMedicinesResponse(List<ClaimMedicine> claims, boolean success) {
        this.claims = claims;
        this.success = success;
    }

    public List<ClaimMedicine> getClaims() {
        return claims;
    }

    public void setClaims(List<ClaimMedicine> claims) {
        this.claims = claims;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public static class ClaimMedicine {
        private int id;
        private double price;
        private String approvalStatus;
        private String reason;
        private int medicineId;
        private String medicineName;

        // Constructor, getters, and setters

        public ClaimMedicine(int id, double price, String approvalStatus, String reason, int medicineId, String medicineName) {
            this.id = id;
            this.price = price;
            this.approvalStatus = approvalStatus;
            this.reason = reason;
            this.medicineId = medicineId;
            this.medicineName = medicineName;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public String getApprovalStatus() {
            return approvalStatus;
        }

        public void setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public int getMedicineId() {
            return medicineId;
        }

        public void setMedicineId(int medicineId) {
            this.medicineId = medicineId;
        }

        public String getMedicineName() {
            return medicineName;
        }

        public void setMedicineName(String medicineName) {
            this.medicineName = medicineName;
        }
    }
}
