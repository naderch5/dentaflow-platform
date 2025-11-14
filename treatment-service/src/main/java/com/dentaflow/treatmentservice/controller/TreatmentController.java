package com.dentaflow.treatmentservice.controller;

import com.dentaflow.treatmentservice.dto.TreatmentRequest;
import com.dentaflow.treatmentservice.dto.TreatmentResponse;
import com.dentaflow.treatmentservice.service.TreatmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/treatments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TreatmentController {

    private final TreatmentService treatmentService;

    @PostMapping
    public ResponseEntity<?> createTreatment(@Valid @RequestBody TreatmentRequest request) {
        try {
            TreatmentResponse response = treatmentService.createTreatment(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/{treatmentId}")
    public ResponseEntity<?> getTreatmentById(@PathVariable UUID treatmentId) {
        try {
            TreatmentResponse response = treatmentService.getTreatmentById(treatmentId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<Page<TreatmentResponse>> getAllTreatments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("treatmentDate").descending());
        Page<TreatmentResponse> treatments = treatmentService.getAllTreatments(pageable);
        return ResponseEntity.ok(treatments);
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Page<TreatmentResponse>> getPatientTreatments(
            @PathVariable UUID patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<TreatmentResponse> treatments = treatmentService.getPatientTreatments(patientId, pageable);
        return ResponseEntity.ok(treatments);
    }

    @GetMapping("/patient/{patientId}/history")
    public ResponseEntity<List<TreatmentResponse>> getPatientTreatmentHistory(
            @PathVariable UUID patientId
    ) {
        List<TreatmentResponse> treatments = treatmentService.getPatientTreatmentHistory(patientId);
        return ResponseEntity.ok(treatments);
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<Page<TreatmentResponse>> getDoctorTreatments(
            @PathVariable UUID doctorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<TreatmentResponse> treatments = treatmentService.getDoctorTreatments(doctorId, pageable);
        return ResponseEntity.ok(treatments);
    }

    @PatchMapping("/{treatmentId}/complete")
    public ResponseEntity<?> completeTreatment(
            @PathVariable UUID treatmentId,
            @RequestParam Double actualCost,
            @RequestParam(required = false) String complications
    ) {
        try {
            TreatmentResponse response = treatmentService.completeTreatment(treatmentId, actualCost, complications);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/patient/{patientId}/total-cost")
    public ResponseEntity<Map<String, Double>> getPatientTotalCost(@PathVariable UUID patientId) {
        Double totalCost = treatmentService.getPatientTotalCost(patientId);
        return ResponseEntity.ok(Map.of("totalCost", totalCost != null ? totalCost : 0.0));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Treatment Service is running!");
    }
}
