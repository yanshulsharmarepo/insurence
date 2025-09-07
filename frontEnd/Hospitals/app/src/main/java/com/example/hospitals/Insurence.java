package com.example.hospitals;

public class Insurence {



    private int id;
    private String name;

    // Constructor
    public Insurence(int medicine_id, String medicine_name) {
        this.id = medicine_id;


        this.name = medicine_name;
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


}
