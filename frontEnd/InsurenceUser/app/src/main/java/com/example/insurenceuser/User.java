package com.example.insurenceuser;

public class User {

    private String mobile_no;
    private String password;
    private String name;  // Optional, if needed for registration

    // Constructor for registration (including the name)
    public User(String mobile_no, String password, String name) {
        this.mobile_no = mobile_no;
        this.password = password;
        this.name = name;
    }

    // Constructor for login (without the name)
    public User(String mobile_no, String password) {
        this.mobile_no = mobile_no;
        this.password = password;
    }

    // Getters and setters
    public String getMobile_no() {
        return mobile_no;
    }

    public void setMobile_no(String mobile_no) {
        this.mobile_no = mobile_no;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
