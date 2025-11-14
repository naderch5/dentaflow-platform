package com.dentaflow.doctorservice.repository;

import com.dentaflow.doctorservice.entity.DoctorCredentials;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DoctorCredentialsRepository extends JpaRepository<DoctorCredentials, UUID> {

    List<DoctorCredentials> findByDoctorId(UUID doctorId);

    List<DoctorCredentials> findByDoctorIdAndCredentialType(
            UUID doctorId,
            DoctorCredentials.CredentialType credentialType);

    @Query("SELECT dc FROM DoctorCredentials dc WHERE dc.doctorId = :doctorId " +
            "ORDER BY dc.issueDate DESC")
    List<DoctorCredentials> findByDoctorIdOrderByIssueDate(@Param("doctorId") UUID doctorId);

    void deleteByDoctorId(UUID doctorId);
}
