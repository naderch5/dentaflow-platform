package com.dentaflow.notificationservice.repository;

import com.dentaflow.notificationservice.entity.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, UUID> {
    Page<Notification> findByRecipientEmail(String email, Pageable pageable);
    Page<Notification> findByStatus(Notification.NotificationStatus status, Pageable pageable);
    List<Notification> findByStatusAndCreatedAtBefore(Notification.NotificationStatus status, java.time.LocalDateTime dateTime);
}

