package com.dentaflow.patient_service.controller;

import com.dentaflow.patient_service.dto.PatientCreateRequest;
import com.dentaflow.patient_service.dto.PatientResponse;
import com.dentaflow.patient_service.dto.PatientUpdateRequest;
import com.dentaflow.patient_service.entity.Patient;
import com.dentaflow.patient_service.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<?> createPatient(@Valid @RequestBody PatientCreateRequest request) {
        try {
            log.info("Creating patient: {} {}", request.getFirstName(), request.getLastName());
            PatientResponse response = patientService.createPatient(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            log.error("Error creating patient: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/{patientId}")
    public ResponseEntity<?> getPatientById(@PathVariable UUID patientId) {
        try {
            PatientResponse response = patientService.getPatientById(patientId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/code/{patientCode}")
    public ResponseEntity<?> getPatientByCode(@PathVariable String patientCode) {
        try {
            PatientResponse response = patientService.getPatientByCode(patientCode);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<Page<PatientResponse>> getAllPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String sortDir
    ) {
        Sort sort = sortDir.equalsIgnoreCase("ASC") ?
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<PatientResponse> patients = patientService.getAllPatients(pageable);
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<PatientResponse>> searchPatients(
            @RequestParam String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<PatientResponse> patients = patientService.searchPatients(query, pageable);
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/active")
    public ResponseEntity<Page<PatientResponse>> getActivePatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<PatientResponse> patients = patientService.getActivePatients(pageable);
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<PatientResponse>> getPatientsByStatus(
            @PathVariable Patient.PatientStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<PatientResponse> patients = patientService.getPatientsByStatus(status, pageable);
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/gender/{gender}")
    public ResponseEntity<Page<PatientResponse>> getPatientsByGender(
            @PathVariable Patient.Gender gender,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<PatientResponse> patients = patientService.getPatientsByGender(gender, pageable);
        return ResponseEntity.ok(patients);
    }

    @PutMapping("/{patientId}")
    public ResponseEntity<?> updatePatient(
            @PathVariable UUID patientId,
            @Valid @RequestBody PatientUpdateRequest request
    ) {
        try {
            PatientResponse response = patientService.updatePatient(patientId, request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{patientId}")
    public ResponseEntity<?> deletePatient(@PathVariable UUID patientId) {
        try {
            patientService.deletePatient(patientId);
            return ResponseEntity.ok(Map.of("message", "Patient deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @PatchMapping("/{patientId}/last-visit")
    public ResponseEntity<?> updateLastVisit(@PathVariable UUID patientId) {
        try {
            patientService.updateLastVisit(patientId);
            return ResponseEntity.ok(Map.of("message", "Last visit updated"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getPatientStats() {
        Long activeCount = patientService.countActivePatients();
        Map<String, Object> stats = new HashMap<>();
        stats.put("activePatients", activeCount);
        stats.put("totalPatients", patientService.getAllPatients(Pageable.unpaged()).getTotalElements());
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Patient Service is running!");
    }
}
