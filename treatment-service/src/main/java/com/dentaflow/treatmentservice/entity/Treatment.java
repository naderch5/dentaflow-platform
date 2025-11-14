package com.dentaflow.treatmentservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "treatments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Treatment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "treatment_id")
    private UUID treatmentId;

    @Column(name = "patient_id", nullable = false)
    private UUID patientId;

    @Column(name = "doctor_id", nullable = false)
    private UUID doctorId;

    @Column(name = "appointment_id")
    private UUID appointmentId;

    @Column(nullable = false, unique = true, length = 50)
    private String treatmentCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "treatment_type", nullable = false)
    private TreatmentType treatmentType;

    @Column(name = "treatment_date", nullable = false)
    private LocalDate treatmentDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TreatmentStatus status = TreatmentStatus.PLANNED;

    @Column(length = 500)
    private String diagnosis;

    @Column(length = 1000)
    private String description;

    @Column(length = 1000)
    private String notes;

    @Column(name = "teeth_numbers", length = 100)
    private String teethNumbers;

    @Column(name = "estimated_cost")
    private Double estimatedCost;

    @Column(name = "actual_cost")
    private Double actualCost;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @Column(name = "follow_up_required")
    private Boolean followUpRequired = false;

    @Column(name = "follow_up_date")
    private LocalDate followUpDate;

    @Column(length = 1000)
    private String prescriptions;

    @Column(length = 500)
    private String complications;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "created_by")
    private String createdBy;

    public enum TreatmentType {
        CONSULTATION,
        CLEANING,
        FILLING,
        ROOT_CANAL,
        EXTRACTION,
        CROWN,
        BRIDGE,
        IMPLANT,
        ORTHODONTICS,
        WHITENING,
        DENTURES,
        GUM_TREATMENT,
        EMERGENCY,
        OTHER
    }

    public enum TreatmentStatus {
        PLANNED,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED,
        POSTPONED
    }
}
