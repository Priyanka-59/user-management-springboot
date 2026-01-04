package com.priyanka.usermanagement.dto;

public class ErrorResponse {
    private int status;
    private String message;

    public ErrorResponse(int status, String message) {
        this.status = status;
        this.message = message;
    }

    public ErrorResponse() {
    }

    // getters
    public int getStatus() { return status; }
    public String getMessage() { return message; }

    // setters (optional, needed if Jackson needs to deserialize)
    public void setStatus(int status) { this.status = status; }
    public void setMessage(String message) { this.message = message; }
}
