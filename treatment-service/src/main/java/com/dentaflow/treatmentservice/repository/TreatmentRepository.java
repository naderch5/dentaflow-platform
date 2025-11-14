package com.dentaflow.treatmentservice.repository;

import com.dentaflow.treatmentservice.entity.Treatment;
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
public interface TreatmentRepository extends JpaRepository<Treatment, UUID> {

    Optional<Treatment> findByTreatmentCode(String treatmentCode);

    Page<Treatment> findByPatientId(UUID patientId, Pageable pageable);

    List<Treatment> findByPatientIdOrderByTreatmentDateDesc(UUID patientId);

    Page<Treatment> findByDoctorId(UUID doctorId, Pageable pageable);

    Page<Treatment> findByStatus(Treatment.TreatmentStatus status, Pageable pageable);

    Page<Treatment> findByTreatmentType(Treatment.TreatmentType treatmentType, Pageable pageable);

    @Query("SELECT t FROM Treatment t WHERE t.patientId = :patientId AND t.status = :status")
    List<Treatment> findByPatientIdAndStatus(@Param("patientId") UUID patientId,
                                             @Param("status") Treatment.TreatmentStatus status);

    @Query("SELECT t FROM Treatment t WHERE t.treatmentDate BETWEEN :startDate AND :endDate")
    List<Treatment> findByDateRange(@Param("startDate") LocalDate startDate,
                                    @Param("endDate") LocalDate endDate);

    @Query("SELECT t FROM Treatment t WHERE t.doctorId = :doctorId " +
            "AND t.treatmentDate BETWEEN :startDate AND :endDate")
    List<Treatment> findDoctorTreatmentsByDateRange(@Param("doctorId") UUID doctorId,
                                                    @Param("startDate") LocalDate startDate,
                                                    @Param("endDate") LocalDate endDate);

    @Query("SELECT COUNT(t) FROM Treatment t WHERE t.status = :status")
    Long countByStatus(@Param("status") Treatment.TreatmentStatus status);

    @Query("SELECT SUM(t.actualCost) FROM Treatment t WHERE t.patientId = :patientId AND t.status = 'COMPLETED'")
    Double getTotalCostByPatient(@Param("patientId") UUID patientId);
}
