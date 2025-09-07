package com.example.insurenceuser;

public class RegisterResponse {
    private String message;
    private boolean success;

    public RegisterResponse(String failed, boolean b) {
        this.message = failed;
        this.success = b;
    }

    // Getters and setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
