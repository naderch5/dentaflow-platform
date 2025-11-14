package com.dentaflow.treatmentservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "treatment_procedures")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TreatmentProcedure {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "procedure_id")
    private UUID procedureId;

    @Column(name = "treatment_id", nullable = false)
    private UUID treatmentId;

    @Column(nullable = false, length = 200)
    private String procedureName;

    @Column(length = 1000)
    private String description;

    @Column(name = "procedure_code", length = 50)
    private String procedureCode;

    @Column(name = "cost")
    private Double cost;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @Column(length = 500)
    private String notes;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
