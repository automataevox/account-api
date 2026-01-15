package com.example.account.dto;

import java.time.LocalDateTime;

public class ErrorResponse {
    private String message;
    private int status;
    private LocalDateTime timestamp;
    private String error;
    private String messsage;

    public ErrorResponse(String message, int status, LocalDateTime timestamp, String error, String messsage) {
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
        this.error = error;
        this.messsage = messsage;
    }

    public ErrorResponse(int value, String string, String message2, LocalDateTime now) {
        //TODO Auto-generated constructor stub
    }

    public String getMessage() {
        return message;
    }
    public int getStatus() {
        return status;
    }
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    public String getError() {
        return error;
    }
    public String getMesssage() {
        return messsage;
    }
}
