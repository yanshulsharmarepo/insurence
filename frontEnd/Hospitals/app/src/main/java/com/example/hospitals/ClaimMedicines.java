package com.example.hospitals;

public class ClaimMedicines {
    private int id;
    private String approvalStatus;
    private String medicineId;
    private String medicineName;
    private double price;
    private String reason;

    // Getter and Setter methods
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(String medicineId) {
        this.medicineId = medicineId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    // Constructor
    public ClaimMedicines(int id, String approvalStatus, String medicineId, String medicineName, double price, String reason) {
        this.id = id;
        this.approvalStatus = approvalStatus;
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.price = price;
        this.reason = reason;
    }

    public ClaimMedicines() {
    }
}