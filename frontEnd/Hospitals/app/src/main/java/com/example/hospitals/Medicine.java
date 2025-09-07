package com.example.hospitals;

public class Medicine {

    private int medicine_id;
    private String medicine_name;

    private int id;
    private String name;

    // Constructor
    public Medicine(int medicine_id, String medicine_name) {
        this.id = medicine_id;
        this.medicine_id = medicine_id;

        this.name = medicine_name;
        this.medicine_name = medicine_name;
    }

    // Getter and Setter methods
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMedicine_name() {
        return medicine_name;
    }

    public void setMedicine_name(String medicine_name) {
        this.name = medicine_name;
        this.medicine_name = medicine_name;
    }

    public int getMedicine_id() {
        return medicine_id;
    }

    public void setMedicine_id(int medicine_id) {
        this.id = medicine_id;
        this.medicine_id = medicine_id;
    }
}
