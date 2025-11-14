package com.dentaflow.billingservice.repository;

import com.dentaflow.billingservice.entity.InsuranceClaim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface InsuranceClaimRepository extends JpaRepository<InsuranceClaim, UUID> {
    List<InsuranceClaim> findByInvoiceId(UUID invoiceId);
    List<InsuranceClaim> findByPatientId(UUID patientId);
}
