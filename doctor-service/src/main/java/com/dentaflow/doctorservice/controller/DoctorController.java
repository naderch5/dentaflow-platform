package com.dentaflow.doctorservice.controller;

import com.dentaflow.doctorservice.dto.DoctorRequest;
import com.dentaflow.doctorservice.dto.DoctorResponse;
import com.dentaflow.doctorservice.dto.DoctorUpdateRequest;
import com.dentaflow.doctorservice.entity.Doctor;
import com.dentaflow.doctorservice.service.DoctorService;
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

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping
    public ResponseEntity<?> createDoctor(@Valid @RequestBody DoctorRequest request) {
        try {
            DoctorResponse response = doctorService.createDoctor(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/{doctorId}")
    public ResponseEntity<?> getDoctorById(@PathVariable UUID doctorId) {
        try {
            DoctorResponse response = doctorService.getDoctorById(doctorId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/code/{doctorCode}")
    public ResponseEntity<?> getDoctorByCode(@PathVariable String doctorCode) {
        try {
            DoctorResponse response = doctorService.getDoctorByCode(doctorCode);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getDoctorByUserId(@PathVariable UUID userId) {
        try {
            DoctorResponse response = doctorService.getDoctorByUserId(userId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<Page<DoctorResponse>> getAllDoctors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String sortDir
    ) {
        Sort sort = sortDir.equalsIgnoreCase("ASC") ?
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<DoctorResponse> doctors = doctorService.getAllDoctors(pageable);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/available")
    public ResponseEntity<Page<DoctorResponse>> getAvailableDoctors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<DoctorResponse> doctors = doctorService.getAvailableDoctors(pageable);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<Page<DoctorResponse>> getDoctorsBySpecialization(
            @PathVariable Doctor.Specialization specialization,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<DoctorResponse> doctors = doctorService.getDoctorsBySpecialization(specialization, pageable);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/specialization/{specialization}/available")
    public ResponseEntity<Page<DoctorResponse>> getAvailableDoctorsBySpecialization(
            @PathVariable Doctor.Specialization specialization,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<DoctorResponse> doctors = doctorService.getAvailableDoctorsBySpecialization(specialization, pageable);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/accepting-new-patients")
    public ResponseEntity<Page<DoctorResponse>> getDoctorsAcceptingNewPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<DoctorResponse> doctors = doctorService.getDoctorsAcceptingNewPatients(pageable);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<DoctorResponse>> searchDoctors(
            @RequestParam String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<DoctorResponse> doctors = doctorService.searchDoctors(query, pageable);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/rating/{minRating}")
    public ResponseEntity<Page<DoctorResponse>> getDoctorsByMinRating(
            @PathVariable Double minRating,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<DoctorResponse> doctors = doctorService.getDoctorsByMinRating(minRating, pageable);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/experience/{minYears}")
    public ResponseEntity<Page<DoctorResponse>> getDoctorsByMinExperience(
            @PathVariable Integer minYears,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<DoctorResponse> doctors = doctorService.getDoctorsByMinExperience(minYears, pageable);
        return ResponseEntity.ok(doctors);
    }

    @PutMapping("/{doctorId}")
    public ResponseEntity<?> updateDoctor(
            @PathVariable UUID doctorId,
            @Valid @RequestBody DoctorUpdateRequest request
    ) {
        try {
            DoctorResponse response = doctorService.updateDoctor(doctorId, request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{doctorId}")
    public ResponseEntity<?> deleteDoctor(@PathVariable UUID doctorId) {
        try {
            doctorService.deleteDoctor(doctorId);
            return ResponseEntity.ok(Map.of("message", "Doctor deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @PatchMapping("/{doctorId}/rating")
    public ResponseEntity<?> updateRating(
            @PathVariable UUID doctorId,
            @RequestParam Double rating
    ) {
        try {
            doctorService.updateRating(doctorId, rating);
            return ResponseEntity.ok(Map.of("message", "Rating updated"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/stats/active")
    public ResponseEntity<Map<String, Long>> getActiveDoctorsCount() {
        Long count = doctorService.countActiveDoctors();
        return ResponseEntity.ok(Map.of("activeDoctor", count));
    }

    @GetMapping("/stats/available")
    public ResponseEntity<Map<String, Long>> getAvailableDoctorsCount() {
        Long count = doctorService.countAvailableDoctors();
        return ResponseEntity.ok(Map.of("availableDoctors", count));
    }

    @GetMapping("/stats/specialization")
    public ResponseEntity<Map<String, Long>> getDoctorsBySpecializationStats() {
        Map<String, Long> stats = doctorService.getDoctorsBySpecializationStats();
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Doctor Service is running!");
    }
}
