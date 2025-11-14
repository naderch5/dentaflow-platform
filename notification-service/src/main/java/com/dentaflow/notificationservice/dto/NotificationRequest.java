package com.dentaflow.notificationservice.dto;

import com.dentaflow.notificationservice.entity.Notification;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NotificationRequest {
    @NotBlank @Email
    private String recipientEmail;

    private String recipientPhone;

    @NotNull
    private Notification.NotificationType notificationType;

    @NotBlank
    private String subject;

    @NotBlank
    private String message;
}
