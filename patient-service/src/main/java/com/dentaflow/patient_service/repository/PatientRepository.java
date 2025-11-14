package com.dentaflow.patient_service.repository;

import com.dentaflow.patient_service.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {

    Optional<Patient> findByPatientCode(String patientCode);

    Optional<Patient> findByEmail(String email);

    Optional<Patient> findByPhoneNumber(String phoneNumber);

    Boolean existsByPatientCode(String patientCode);

    Boolean existsByEmail(String email);

    Page<Patient> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName, String lastName, Pageable pageable);

    Page<Patient> findByPatientStatus(Patient.PatientStatus status, Pageable pageable);

    Page<Patient> findByIsActiveTrue(Pageable pageable);

    @Query("SELECT p FROM Patient p WHERE p.gender = :gender AND p.isActive = true")
    Page<Patient> findByGender(@Param("gender") Patient.Gender gender, Pageable pageable);

    @Query("SELECT p FROM Patient p WHERE " +
            "LOWER(p.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(p.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(p.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "p.phoneNumber LIKE CONCAT('%', :searchTerm, '%')")
    Page<Patient> searchPatients(@Param("searchTerm") String searchTerm, Pageable pageable);

    @Query("SELECT p FROM Patient p WHERE p.dateOfBirth BETWEEN :startDate AND :endDate")
    List<Patient> findPatientsByBirthdateRange(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);

    @Query("SELECT p FROM Patient p WHERE p.bloodType = :bloodType AND p.isActive = true")
    Page<Patient> findByBloodType(@Param("bloodType") String bloodType, Pageable pageable);

    @Query("SELECT COUNT(p) FROM Patient p WHERE p.isActive = true AND p.patientStatus = 'ACTIVE'")
    Long countActivePatients();
}
