package com.dentaflow.doctorservice.dto;

import com.dentaflow.doctorservice.entity.Doctor;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class DoctorRequest {

    private UUID userId;

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 100)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 100)
    private String lastName;

    private String title;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email address")
    private String email;

    @Pattern(regexp = "^[0-9]{10,20}$", message = "Invalid phone number")
    private String phoneNumber;

    @PastOrPresent(message = "Date of birth cannot be in the future")
    private LocalDate dateOfBirth;

    private Doctor.Gender gender;

    private String address;
    private String city;
    private String state;
    private String postalCode;
    private String country;

    @NotNull(message = "Specialization is required")
    private Doctor.Specialization specialization;

    @NotBlank(message = "License number is required")
    private String licenseNumber;

    private LocalDate licenseExpiryDate;

    @Min(value = 0, message = "Years of experience cannot be negative")
    private Integer yearsOfExperience;

    private String education;
    private String bio;
    private String languages;

    @Min(value = 0, message = "Consultation fee cannot be negative")
    private Double consultationFee;

    private String profileImageUrl;
    private Boolean isAcceptingNewPatients = true;
}
