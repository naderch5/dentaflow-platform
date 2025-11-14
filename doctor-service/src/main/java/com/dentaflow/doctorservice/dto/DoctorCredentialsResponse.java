package com.dentaflow.doctorservice.dto;

import com.dentaflow.doctorservice.entity.DoctorCredentials;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorCredentialsResponse {

    private UUID credentialId;
    private UUID doctorId;
    private DoctorCredentials.CredentialType credentialType;
    private String title;
    private String institution;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String credentialNumber;
    private String description;
    private String documentUrl;

    public static DoctorCredentialsResponse fromEntity(DoctorCredentials credentials) {
        return DoctorCredentialsResponse.builder()
                .credentialId(credentials.getCredentialId())
                .doctorId(credentials.getDoctorId())
                .credentialType(credentials.getCredentialType())
                .title(credentials.getTitle())
                .institution(credentials.getInstitution())
                .issueDate(credentials.getIssueDate())
                .expiryDate(credentials.getExpiryDate())
                .credentialNumber(credentials.getCredentialNumber())
                .description(credentials.getDescription())
                .documentUrl(credentials.getDocumentUrl())
                .build();
    }
}
