package com.dentaflow.billingservice.entity;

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
@Table(name = "insurance_claims")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsuranceClaim {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "claim_id")
    private UUID claimId;

    @Column(name = "invoice_id", nullable = false)
    private UUID invoiceId;

    @Column(name = "patient_id", nullable = false)
    private UUID patientId;

    @Column(name = "claim_amount")
    private Double claimAmount = 0.0;

    @Column(name = "approved_amount")
    private Double approvedAmount = 0.0;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private ClaimStatus status = ClaimStatus.SUBMITTED;

    @Column(name = "insurance_provider", length = 200)
    private String insuranceProvider;

    @Column(name = "claim_number", length = 100)
    private String claimNumber;

    @Column(name = "submission_date")
    private LocalDate submissionDate;

    @Column(name = "approval_date")
    private LocalDate approvalDate;

    @Column(length = 1000)
    private String notes;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public enum ClaimStatus {
        SUBMITTED, UNDER_REVIEW, APPROVED, REJECTED, PAID
    }
}
