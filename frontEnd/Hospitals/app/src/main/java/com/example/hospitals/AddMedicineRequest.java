package com.example.hospitals;

public class AddMedicineRequest {
    private String token;
    private int medicine_id;
    private double price;
    private int claims_id;

    public AddMedicineRequest(String token, int medicine_id, double price, int claims_id) {
        this.token = token;
        this.medicine_id = medicine_id;
        this.price = price;
        this.claims_id = claims_id;
    }

    public String getToken() {
        return token;
    }

    public int getMedicine_id() {
        return medicine_id;
    }

    public double getPrice() {
        return price;
    }

    public int getClaims_id() {
        return claims_id;
    }
}
