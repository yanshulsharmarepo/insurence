package com.example.insurence;

public class MedicineApproval {
    private String token;  // Authentication token
    private int id;        // Medicine approval ID
    private String status; // Approval status (e.g., "approved", "rejected")
    private String reason; // Reason for approval/rejection

    // Constructor, getters, and setters

    public MedicineApproval(String token, int id, String status, String reason) {
        this.token = token;
        this.id = id;
        this.status = status;
        this.reason = reason;
    }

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

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
