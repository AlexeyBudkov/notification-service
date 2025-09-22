package com.example.notificationservice.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class NotifyRequest {

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String operation; // "CREATE" или "DELETE"

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }
}