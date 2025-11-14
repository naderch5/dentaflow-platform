package com.dentaflow.patient_service.dto;

import com.dentaflow.patient_service.entity.Patient;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientCreateRequest {

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 100)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 100)
    private String lastName;

    @NotNull(message = "Date of birth is required")
    @PastOrPresent(message = "Date of birth cannot be in the future")
    private LocalDate dateOfBirth;

    @NotNull(message = "Gender is required")
    private Patient.Gender gender;

    @Pattern(regexp = "^[0-9]{10,20}$", message = "Invalid phone number")
    private String phoneNumber;

    @Email(message = "Invalid email address")
    private String email;

    private String address;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private String bloodType;
    private String allergies;
    private String medicalHistory;
    private String currentMedications;
    private String insuranceProvider;
    private String insurancePolicyNumber;
    private String insuranceGroupNumber;
    private String emergencyContactName;
    private String emergencyContactPhone;
    private String emergencyContactRelationship;
}
