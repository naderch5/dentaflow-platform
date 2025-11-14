package com.dentaflow.doctorservice.dto;

import com.dentaflow.doctorservice.entity.DoctorCredentials;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class DoctorCredentialsRequest {

    @NotNull(message = "Doctor ID is required")
    private UUID doctorId;

    @NotNull(message = "Credential type is required")
    private DoctorCredentials.CredentialType credentialType;

    @NotBlank(message = "Title is required")
    private String title;

    private String institution;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String credentialNumber;
    private String description;
    private String documentUrl;
}
