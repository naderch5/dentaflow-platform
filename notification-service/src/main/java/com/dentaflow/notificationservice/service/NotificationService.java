package com.dentaflow.notificationservice.service;

import com.dentaflow.notificationservice.dto.NotificationRequest;
import com.dentaflow.notificationservice.dto.NotificationResponse;
import com.dentaflow.notificationservice.entity.Notification;
import com.dentaflow.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final JavaMailSender mailSender;

    @Transactional
    public NotificationResponse sendNotification(NotificationRequest request) {
        log.info("Sending notification to: {}", request.getRecipientEmail());

        Notification notification = Notification.builder()
                .recipientEmail(request.getRecipientEmail())
                .recipientPhone(request.getRecipientPhone())
                .notificationType(request.getNotificationType())
                .subject(request.getSubject())
                .message(request.getMessage())
                .status(Notification.NotificationStatus.PENDING)
                .build();

        Notification saved = notificationRepository.save(notification);

        // Send based on type
        try {
            if (request.getNotificationType() == Notification.NotificationType.EMAIL ||
                    request.getNotificationType() == Notification.NotificationType.BOTH) {
                sendEmail(request.getRecipientEmail(), request.getSubject(), request.getMessage());
            }

            if (request.getNotificationType() == Notification.NotificationType.SMS ||
                    request.getNotificationType() == Notification.NotificationType.BOTH) {
                sendSMS(request.getRecipientPhone(), request.getMessage());
            }

            saved.setStatus(Notification.NotificationStatus.SENT);
            saved.setSentAt(LocalDateTime.now());
            log.info("Notification sent successfully");

        } catch (Exception e) {
            saved.setStatus(Notification.NotificationStatus.FAILED);
            saved.setErrorMessage(e.getMessage());
            log.error("Failed to send notification: {}", e.getMessage());
        }

        notificationRepository.save(saved);
        return NotificationResponse.fromEntity(saved);
    }

    private void sendEmail(String to, String subject, String text) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("noreply@dentaflow.com");
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            mailSender.send(message);
            log.info("Email sent to: {}", to);
        } catch (Exception e) {
            log.error("Email sending failed: {}", e.getMessage());
            throw new RuntimeException("Email sending failed: " + e.getMessage());
        }
    }

    private void sendSMS(String phoneNumber, String message) {
        // Simulated SMS - In production, integrate with Twilio, AWS SNS, etc.
        log.info("SMS sent to {}: {}", phoneNumber, message);
        // TODO: Integrate real SMS provider
    }

    public NotificationResponse getNotificationById(UUID notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        return NotificationResponse.fromEntity(notification);
    }

    public Page<NotificationResponse> getAllNotifications(Pageable pageable) {
        return notificationRepository.findAll(pageable)
                .map(NotificationResponse::fromEntity);
    }

    public Page<NotificationResponse> getNotificationsByEmail(String email, Pageable pageable) {
        return notificationRepository.findByRecipientEmail(email, pageable)
                .map(NotificationResponse::fromEntity);
    }

    public Page<NotificationResponse> getNotificationsByStatus(
            Notification.NotificationStatus status, Pageable pageable) {
        return notificationRepository.findByStatus(status, pageable)
                .map(NotificationResponse::fromEntity);
    }
}
