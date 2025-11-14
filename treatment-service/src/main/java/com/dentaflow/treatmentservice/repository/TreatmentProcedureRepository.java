package com.dentaflow.treatmentservice.repository;

import com.dentaflow.treatmentservice.entity.TreatmentProcedure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TreatmentProcedureRepository extends JpaRepository<TreatmentProcedure, UUID> {

    List<TreatmentProcedure> findByTreatmentId(UUID treatmentId);

    void deleteByTreatmentId(UUID treatmentId);
}
