package com.dentaflow.treatmentservice.dto;

import com.dentaflow.treatmentservice.entity.Treatment;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TreatmentResponse {
    private UUID treatmentId;
    private UUID patientId;
    private UUID doctorId;
    private UUID appointmentId;
    private String treatmentCode;
    private Treatment.TreatmentType treatmentType;
    private LocalDate treatmentDate;
    private Treatment.TreatmentStatus status;
    private String diagnosis;
    private String description;
    private String notes;
    private String teethNumbers;
    private Double estimatedCost;
    private Double actualCost;
    private Integer durationMinutes;
    private Boolean followUpRequired;
    private LocalDate followUpDate;
    private String prescriptions;
    private String complications;
    private LocalDateTime completedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static TreatmentResponse fromEntity(Treatment treatment) {
        return TreatmentResponse.builder()
                .treatmentId(treatment.getTreatmentId())
                .patientId(treatment.getPatientId())
                .doctorId(treatment.getDoctorId())
                .appointmentId(treatment.getAppointmentId())
                .treatmentCode(treatment.getTreatmentCode())
                .treatmentType(treatment.getTreatmentType())
                .treatmentDate(treatment.getTreatmentDate())
                .status(treatment.getStatus())
                .diagnosis(treatment.getDiagnosis())
                .description(treatment.getDescription())
                .notes(treatment.getNotes())
                .teethNumbers(treatment.getTeethNumbers())
                .estimatedCost(treatment.getEstimatedCost())
                .actualCost(treatment.getActualCost())
                .durationMinutes(treatment.getDurationMinutes())
                .followUpRequired(treatment.getFollowUpRequired())
                .followUpDate(treatment.getFollowUpDate())
                .prescriptions(treatment.getPrescriptions())
                .complications(treatment.getComplications())
                .completedAt(treatment.getCompletedAt())
                .createdAt(treatment.getCreatedAt())
                .updatedAt(treatment.getUpdatedAt())
                .build();
    }
}
