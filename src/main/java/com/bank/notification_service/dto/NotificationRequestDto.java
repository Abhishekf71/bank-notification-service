package com.bank.notification_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NotificationRequestDto {

    @NotBlank(message = "Message cannot be empty")
    private String message;

    @NotBlank(message = "Type is required (SMS/EMAIL)")
    private String type;

    @Email(message = "Invalid email format")
    private String email;

    private String phone;
}