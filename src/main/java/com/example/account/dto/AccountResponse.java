package com.example.account.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class AccountResponse {
    private UUID id;
    private String email;
    private String status;
    private LocalDateTime createdAt;
    private BigDecimal balance;

    public AccountResponse(UUID id, String email, String status, LocalDateTime createdAt, BigDecimal balance) {
        this.id = id;
        this.email = email;
        this.status = status;
        this.createdAt = createdAt;
        this.balance = balance;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }


    public String getStatus() {
        return status;
    }


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}