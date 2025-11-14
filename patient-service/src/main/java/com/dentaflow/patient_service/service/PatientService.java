package com.dentaflow.patient_service.service;

import com.dentaflow.patient_service.dto.PatientCreateRequest;
import com.dentaflow.patient_service.dto.PatientResponse;
import com.dentaflow.patient_service.dto.PatientUpdateRequest;
import com.dentaflow.patient_service.entity.Patient;
import com.dentaflow.patient_service.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public PatientResponse createPatient(PatientCreateRequest request) {
        log.info("Creating new patient: {} {}", request.getFirstName(), request.getLastName());

        if (request.getEmail() != null && patientRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        String patientCode = generatePatientCode();

        Patient patient = Patient.builder()
                .patientCode(patientCode)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .phoneNumber(request.getPhoneNumber())
                .email(request.getEmail())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .postalCode(request.getPostalCode())
                .country(request.getCountry())
                .bloodType(request.getBloodType())
                .allergies(request.getAllergies())
                .medicalHistory(request.getMedicalHistory())
                .currentMedications(request.getCurrentMedications())
                .insuranceProvider(request.getInsuranceProvider())
                .insurancePolicyNumber(request.getInsurancePolicyNumber())
                .insuranceGroupNumber(request.getInsuranceGroupNumber())
                .emergencyContactName(request.getEmergencyContactName())
                .emergencyContactPhone(request.getEmergencyContactPhone())
                .emergencyContactRelationship(request.getEmergencyContactRelationship())
                .patientStatus(Patient.PatientStatus.ACTIVE)
                .isActive(true)
                .build();

        Patient savedPatient = patientRepository.save(patient);
        log.info("Patient created with ID: {}", savedPatient.getPatientId());

        return PatientResponse.fromEntity(savedPatient);
    }

    public PatientResponse getPatientById(UUID patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return PatientResponse.fromEntity(patient);
    }

    public PatientResponse getPatientByCode(String patientCode) {
        Patient patient = patientRepository.findByPatientCode(patientCode)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return PatientResponse.fromEntity(patient);
    }

    public Page<PatientResponse> getAllPatients(Pageable pageable) {
        return patientRepository.findAll(pageable)
                .map(PatientResponse::fromEntity);
    }

    public Page<PatientResponse> searchPatients(String searchTerm, Pageable pageable) {
        return patientRepository.searchPatients(searchTerm, pageable)
                .map(PatientResponse::fromEntity);
    }

    public Page<PatientResponse> getActivePatients(Pageable pageable) {
        return patientRepository.findByIsActiveTrue(pageable)
                .map(PatientResponse::fromEntity);
    }

    public Page<PatientResponse> getPatientsByStatus(Patient.PatientStatus status, Pageable pageable) {
        return patientRepository.findByPatientStatus(status, pageable)
                .map(PatientResponse::fromEntity);
    }

    public Page<PatientResponse> getPatientsByGender(Patient.Gender gender, Pageable pageable) {
        return patientRepository.findByGender(gender, pageable)
                .map(PatientResponse::fromEntity);
    }

    @Transactional
    public PatientResponse updatePatient(UUID patientId, PatientUpdateRequest request) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        if (request.getFirstName() != null) patient.setFirstName(request.getFirstName());
        if (request.getLastName() != null) patient.setLastName(request.getLastName());
        if (request.getDateOfBirth() != null) patient.setDateOfBirth(request.getDateOfBirth());
        if (request.getGender() != null) patient.setGender(request.getGender());
        if (request.getPhoneNumber() != null) patient.setPhoneNumber(request.getPhoneNumber());
        if (request.getEmail() != null) patient.setEmail(request.getEmail());
        if (request.getAddress() != null) patient.setAddress(request.getAddress());
        if (request.getCity() != null) patient.setCity(request.getCity());
        if (request.getState() != null) patient.setState(request.getState());
        if (request.getPostalCode() != null) patient.setPostalCode(request.getPostalCode());
        if (request.getCountry() != null) patient.setCountry(request.getCountry());
        if (request.getBloodType() != null) patient.setBloodType(request.getBloodType());
        if (request.getAllergies() != null) patient.setAllergies(request.getAllergies());
        if (request.getMedicalHistory() != null) patient.setMedicalHistory(request.getMedicalHistory());
        if (request.getCurrentMedications() != null) patient.setCurrentMedications(request.getCurrentMedications());
        if (request.getInsuranceProvider() != null) patient.setInsuranceProvider(request.getInsuranceProvider());
        if (request.getInsurancePolicyNumber() != null) patient.setInsurancePolicyNumber(request.getInsurancePolicyNumber());
        if (request.getInsuranceGroupNumber() != null) patient.setInsuranceGroupNumber(request.getInsuranceGroupNumber());
        if (request.getEmergencyContactName() != null) patient.setEmergencyContactName(request.getEmergencyContactName());
        if (request.getEmergencyContactPhone() != null) patient.setEmergencyContactPhone(request.getEmergencyContactPhone());
        if (request.getEmergencyContactRelationship() != null) patient.setEmergencyContactRelationship(request.getEmergencyContactRelationship());

        Patient updatedPatient = patientRepository.save(patient);
        return PatientResponse.fromEntity(updatedPatient);
    }

    @Transactional
    public void deletePatient(UUID patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        patient.setIsActive(false);
        patient.setPatientStatus(Patient.PatientStatus.INACTIVE);
        patientRepository.save(patient);
    }

    @Transactional
    public void updateLastVisit(UUID patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        patient.setLastVisit(LocalDateTime.now());
        patientRepository.save(patient);
    }

    public Long countActivePatients() {
        return patientRepository.countActivePatients();
    }

    private String generatePatientCode() {
        long count = patientRepository.count() + 1;
        return String.format("PAT%06d", count);
    }
}
