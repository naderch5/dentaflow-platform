package com.dentaflow.doctorservice.repository;

import com.dentaflow.doctorservice.entity.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, UUID> {

    Optional<Doctor> findByDoctorCode(String doctorCode);

    Optional<Doctor> findByEmail(String email);

    Optional<Doctor> findByUserId(UUID userId);

    Optional<Doctor> findByLicenseNumber(String licenseNumber);

    Boolean existsByEmail(String email);

    Boolean existsByLicenseNumber(String licenseNumber);

    Page<Doctor> findBySpecialization(Doctor.Specialization specialization, Pageable pageable);

    Page<Doctor> findByStatus(Doctor.DoctorStatus status, Pageable pageable);

    @Query("SELECT d FROM Doctor d WHERE d.status = 'ACTIVE' AND d.isAvailable = true")
    Page<Doctor> findAvailableDoctors(Pageable pageable);

    @Query("SELECT d FROM Doctor d WHERE d.specialization = :specialization " +
            "AND d.status = 'ACTIVE' AND d.isAvailable = true")
    Page<Doctor> findAvailableDoctorsBySpecialization(
            @Param("specialization") Doctor.Specialization specialization,
            Pageable pageable);

    @Query("SELECT d FROM Doctor d WHERE d.isAcceptingNewPatients = true " +
            "AND d.status = 'ACTIVE' AND d.isAvailable = true")
    Page<Doctor> findDoctorsAcceptingNewPatients(Pageable pageable);

    @Query("SELECT d FROM Doctor d WHERE " +
            "LOWER(d.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(d.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(d.email) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<Doctor> searchDoctors(@Param("searchTerm") String searchTerm, Pageable pageable);

    @Query("SELECT d FROM Doctor d WHERE d.rating >= :minRating AND d.status = 'ACTIVE'")
    Page<Doctor> findByMinRating(@Param("minRating") Double minRating, Pageable pageable);

    @Query("SELECT d FROM Doctor d WHERE d.yearsOfExperience >= :minYears AND d.status = 'ACTIVE'")
    Page<Doctor> findByMinExperience(@Param("minYears") Integer minYears, Pageable pageable);

    @Query("SELECT COUNT(d) FROM Doctor d WHERE d.status = 'ACTIVE'")
    Long countActiveDoctors();

    @Query("SELECT COUNT(d) FROM Doctor d WHERE d.status = 'ACTIVE' AND d.isAvailable = true")
    Long countAvailableDoctors();

    @Query("SELECT d.specialization, COUNT(d) FROM Doctor d " +
            "WHERE d.status = 'ACTIVE' GROUP BY d.specialization")
    List<Object[]> countDoctorsBySpecialization();
}
