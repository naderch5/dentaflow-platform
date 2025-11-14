package com.dentaflow.treatmentservice.service;

import com.dentaflow.treatmentservice.dto.TreatmentRequest;
import com.dentaflow.treatmentservice.dto.TreatmentResponse;
import com.dentaflow.treatmentservice.entity.Treatment;
import com.dentaflow.treatmentservice.repository.TreatmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TreatmentService {

    private final TreatmentRepository treatmentRepository;

    @Transactional
    public TreatmentResponse createTreatment(TreatmentRequest request) {
        log.info("Creating treatment for patient: {}", request.getPatientId());

        String treatmentCode = generateTreatmentCode();

        Treatment treatment = Treatment.builder()
                .patientId(request.getPatientId())
                .doctorId(request.getDoctorId())
                .appointmentId(request.getAppointmentId())
                .treatmentCode(treatmentCode)
                .treatmentType(request.getTreatmentType())
                .treatmentDate(request.getTreatmentDate())
                .status(Treatment.TreatmentStatus.PLANNED)
                .diagnosis(request.getDiagnosis())
                .description(request.getDescription())
                .notes(request.getNotes())
                .teethNumbers(request.getTeethNumbers())
                .estimatedCost(request.getEstimatedCost())
                .durationMinutes(request.getDurationMinutes())
                .followUpRequired(request.getFollowUpRequired())
                .followUpDate(request.getFollowUpDate())
                .prescriptions(request.getPrescriptions())
                .build();

        Treatment saved = treatmentRepository.save(treatment);
        log.info("Treatment created with ID: {}", saved.getTreatmentId());

        return TreatmentResponse.fromEntity(saved);
    }

    public TreatmentResponse getTreatmentById(UUID treatmentId) {
        Treatment treatment = treatmentRepository.findById(treatmentId)
                .orElseThrow(() -> new RuntimeException("Treatment not found"));
        return TreatmentResponse.fromEntity(treatment);
    }

    public Page<TreatmentResponse> getAllTreatments(Pageable pageable) {
        return treatmentRepository.findAll(pageable)
                .map(TreatmentResponse::fromEntity);
    }

    public Page<TreatmentResponse> getPatientTreatments(UUID patientId, Pageable pageable) {
        return treatmentRepository.findByPatientId(patientId, pageable)
                .map(TreatmentResponse::fromEntity);
    }

    public List<TreatmentResponse> getPatientTreatmentHistory(UUID patientId) {
        return treatmentRepository.findByPatientIdOrderByTreatmentDateDesc(patientId)
                .stream()
                .map(TreatmentResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public Page<TreatmentResponse> getDoctorTreatments(UUID doctorId, Pageable pageable) {
        return treatmentRepository.findByDoctorId(doctorId, pageable)
                .map(TreatmentResponse::fromEntity);
    }

    @Transactional
    public TreatmentResponse completeTreatment(UUID treatmentId, Double actualCost, String complications) {
        Treatment treatment = treatmentRepository.findById(treatmentId)
                .orElseThrow(() -> new RuntimeException("Treatment not found"));

        treatment.setStatus(Treatment.TreatmentStatus.COMPLETED);
        treatment.setActualCost(actualCost);
        treatment.setComplications(complications);
        treatment.setCompletedAt(LocalDateTime.now());

        Treatment updated = treatmentRepository.save(treatment);
        return TreatmentResponse.fromEntity(updated);
    }

    public Double getPatientTotalCost(UUID patientId) {
        return treatmentRepository.getTotalCostByPatient(patientId);
    }

    private String generateTreatmentCode() {
        long count = treatmentRepository.count() + 1;
        return String.format("TRT%06d", count);
    }
}
