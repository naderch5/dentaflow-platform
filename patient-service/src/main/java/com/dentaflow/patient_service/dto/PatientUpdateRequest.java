package com.dentaflow.patient_service.dto;

import com.dentaflow.patient_service.entity.Patient;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientUpdateRequest {

    private String firstName;
    private String lastName;

    @PastOrPresent(message = "Date of birth cannot be in the future")
    private LocalDate dateOfBirth;

    private Patient.Gender gender;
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
