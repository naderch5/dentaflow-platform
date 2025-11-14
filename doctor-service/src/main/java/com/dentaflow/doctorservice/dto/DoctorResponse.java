package com.dentaflow.doctorservice.dto;

import com.dentaflow.doctorservice.entity.Doctor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorResponse {

    private UUID doctorId;
    private UUID userId;
    private String doctorCode;
    private String firstName;
    private String lastName;
    private String title;
    private String fullName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private Integer age;
    private Doctor.Gender gender;
    private String address;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private Doctor.Specialization specialization;
    private String licenseNumber;
    private LocalDate licenseExpiryDate;
    private Integer yearsOfExperience;
    private String education;
    private String bio;
    private String languages;
    private Double consultationFee;
    private Double rating;
    private Integer totalReviews;
    private String profileImageUrl;
    private Doctor.DoctorStatus status;
    private Boolean isAvailable;
    private Boolean isAcceptingNewPatients;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static DoctorResponse fromEntity(Doctor doctor) {
        return DoctorResponse.builder()
                .doctorId(doctor.getDoctorId())
                .userId(doctor.getUserId())
                .doctorCode(doctor.getDoctorCode())
                .firstName(doctor.getFirstName())
                .lastName(doctor.getLastName())
                .title(doctor.getTitle())
                .fullName(doctor.getTitle() != null ?
                        doctor.getTitle() + " " + doctor.getFirstName() + " " + doctor.getLastName() :
                        doctor.getFirstName() + " " + doctor.getLastName())
                .email(doctor.getEmail())
                .phoneNumber(doctor.getPhoneNumber())
                .dateOfBirth(doctor.getDateOfBirth())
                .age(doctor.getAge())
                .gender(doctor.getGender())
                .address(doctor.getAddress())
                .city(doctor.getCity())
                .state(doctor.getState())
                .postalCode(doctor.getPostalCode())
                .country(doctor.getCountry())
                .specialization(doctor.getSpecialization())
                .licenseNumber(doctor.getLicenseNumber())
                .licenseExpiryDate(doctor.getLicenseExpiryDate())
                .yearsOfExperience(doctor.getYearsOfExperience())
                .education(doctor.getEducation())
                .bio(doctor.getBio())
                .languages(doctor.getLanguages())
                .consultationFee(doctor.getConsultationFee())
                .rating(doctor.getRating())
                .totalReviews(doctor.getTotalReviews())
                .profileImageUrl(doctor.getProfileImageUrl())
                .status(doctor.getStatus())
                .isAvailable(doctor.getIsAvailable())
                .isAcceptingNewPatients(doctor.getIsAcceptingNewPatients())
                .createdAt(doctor.getCreatedAt())
                .updatedAt(doctor.getUpdatedAt())
                .build();
    }
}
