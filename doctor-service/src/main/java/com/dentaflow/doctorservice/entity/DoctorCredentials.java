package com.dentaflow.doctorservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "doctor_credentials")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorCredentials {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "credential_id")
    private UUID credentialId;

    @Column(name = "doctor_id", nullable = false)
    private UUID doctorId;

    @Enumerated(EnumType.STRING)
    @Column(name = "credential_type", nullable = false)
    private CredentialType credentialType;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 200)
    private String institution;

    @Column(name = "issue_date")
    private LocalDate issueDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(length = 100)
    private String credentialNumber;

    @Column(length = 1000)
    private String description;

    @Column(name = "document_url")
    private String documentUrl;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public enum CredentialType {
        DEGREE,
        CERTIFICATION,
        LICENSE,
        FELLOWSHIP,
        MEMBERSHIP,
        AWARD
    }
}
