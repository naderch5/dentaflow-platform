package com.dentaflow.treatmentservice.repository;

import com.dentaflow.treatmentservice.entity.TreatmentPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TreatmentPlanRepository extends JpaRepository<TreatmentPlan, UUID> {

    Optional<TreatmentPlan> findByPlanCode(String planCode);

    List<TreatmentPlan> findByPatientId(UUID patientId);

    List<TreatmentPlan> findByDoctorId(UUID doctorId);

    List<TreatmentPlan> findByPatientIdAndStatus(UUID patientId, TreatmentPlan.PlanStatus status);
}
