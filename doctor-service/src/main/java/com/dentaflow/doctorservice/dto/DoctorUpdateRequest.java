package com.dentaflow.doctorservice.dto;

import com.dentaflow.doctorservice.entity.Doctor;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.time.LocalDate;

@Data
public class DoctorUpdateRequest {

    private String firstName;
    private String lastName;
    private String title;

    @Email(message = "Invalid email address")
    private String email;

    private String phoneNumber;
    private LocalDate dateOfBirth;
    private Doctor.Gender gender;
    private String address;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private Doctor.Specialization specialization;
    private LocalDate licenseExpiryDate;

    @Min(value = 0, message = "Years of experience cannot be negative")
    private Integer yearsOfExperience;

    private String education;
    private String bio;
    private String languages;

    @Min(value = 0, message = "Consultation fee cannot be negative")
    private Double consultationFee;

    private String profileImageUrl;
    private Doctor.DoctorStatus status;
    private Boolean isAvailable;
    private Boolean isAcceptingNewPatients;
}
