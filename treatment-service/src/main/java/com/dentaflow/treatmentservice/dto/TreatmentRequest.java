package com.dentaflow.treatmentservice.dto;

import com.dentaflow.treatmentservice.entity.Treatment;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class TreatmentRequest {
    @NotNull private UUID patientId;
    @NotNull private UUID doctorId;
    private UUID appointmentId;
    @NotNull private Treatment.TreatmentType treatmentType;
    @NotNull private LocalDate treatmentDate;
    private String diagnosis;
    private String description;
    private String notes;
    private String teethNumbers;
    private Double estimatedCost;
    private Integer durationMinutes;
    private Boolean followUpRequired = false;
    private LocalDate followUpDate;
    private String prescriptions;
}
