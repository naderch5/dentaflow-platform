package com.dentaflow.doctorservice.service;

import com.dentaflow.doctorservice.dto.DoctorRequest;
import com.dentaflow.doctorservice.dto.DoctorResponse;
import com.dentaflow.doctorservice.dto.DoctorUpdateRequest;
import com.dentaflow.doctorservice.entity.Doctor;
import com.dentaflow.doctorservice.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DoctorService {

    private final DoctorRepository doctorRepository;

    @Transactional
    public DoctorResponse createDoctor(DoctorRequest request) {
        log.info("Creating doctor: {} {}", request.getFirstName(), request.getLastName());

        if (doctorRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (doctorRepository.existsByLicenseNumber(request.getLicenseNumber())) {
            throw new RuntimeException("License number already exists");
        }

        String doctorCode = generateDoctorCode();

        Doctor doctor = Doctor.builder()
                .userId(request.getUserId())
                .doctorCode(doctorCode)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .title(request.getTitle())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .postalCode(request.getPostalCode())
                .country(request.getCountry())
                .specialization(request.getSpecialization())
                .licenseNumber(request.getLicenseNumber())
                .licenseExpiryDate(request.getLicenseExpiryDate())
                .yearsOfExperience(request.getYearsOfExperience())
                .education(request.getEducation())
                .bio(request.getBio())
                .languages(request.getLanguages())
                .consultationFee(request.getConsultationFee())
                .profileImageUrl(request.getProfileImageUrl())
                .isAcceptingNewPatients(request.getIsAcceptingNewPatients())
                .status(Doctor.DoctorStatus.ACTIVE)
                .isAvailable(true)
                .build();

        Doctor saved = doctorRepository.save(doctor);
        log.info("Doctor created with ID: {}", saved.getDoctorId());

        return DoctorResponse.fromEntity(saved);
    }

    public DoctorResponse getDoctorById(UUID doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        return DoctorResponse.fromEntity(doctor);
    }

    public DoctorResponse getDoctorByCode(String doctorCode) {
        Doctor doctor = doctorRepository.findByDoctorCode(doctorCode)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        return DoctorResponse.fromEntity(doctor);
    }

    public DoctorResponse getDoctorByUserId(UUID userId) {
        Doctor doctor = doctorRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        return DoctorResponse.fromEntity(doctor);
    }

    public Page<DoctorResponse> getAllDoctors(Pageable pageable) {
        return doctorRepository.findAll(pageable)
                .map(DoctorResponse::fromEntity);
    }

    public Page<DoctorResponse> getAvailableDoctors(Pageable pageable) {
        return doctorRepository.findAvailableDoctors(pageable)
                .map(DoctorResponse::fromEntity);
    }

    public Page<DoctorResponse> getDoctorsBySpecialization(
            Doctor.Specialization specialization, Pageable pageable) {
        return doctorRepository.findBySpecialization(specialization, pageable)
                .map(DoctorResponse::fromEntity);
    }

    public Page<DoctorResponse> getAvailableDoctorsBySpecialization(
            Doctor.Specialization specialization, Pageable pageable) {
        return doctorRepository.findAvailableDoctorsBySpecialization(specialization, pageable)
                .map(DoctorResponse::fromEntity);
    }

    public Page<DoctorResponse> getDoctorsAcceptingNewPatients(Pageable pageable) {
        return doctorRepository.findDoctorsAcceptingNewPatients(pageable)
                .map(DoctorResponse::fromEntity);
    }

    public Page<DoctorResponse> searchDoctors(String searchTerm, Pageable pageable) {
        return doctorRepository.searchDoctors(searchTerm, pageable)
                .map(DoctorResponse::fromEntity);
    }

    public Page<DoctorResponse> getDoctorsByMinRating(Double minRating, Pageable pageable) {
        return doctorRepository.findByMinRating(minRating, pageable)
                .map(DoctorResponse::fromEntity);
    }

    public Page<DoctorResponse> getDoctorsByMinExperience(Integer minYears, Pageable pageable) {
        return doctorRepository.findByMinExperience(minYears, pageable)
                .map(DoctorResponse::fromEntity);
    }

    @Transactional
    public DoctorResponse updateDoctor(UUID doctorId, DoctorUpdateRequest request) {
        log.info("Updating doctor: {}", doctorId);

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        if (request.getFirstName() != null) doctor.setFirstName(request.getFirstName());
        if (request.getLastName() != null) doctor.setLastName(request.getLastName());
        if (request.getTitle() != null) doctor.setTitle(request.getTitle());
        if (request.getEmail() != null) doctor.setEmail(request.getEmail());
        if (request.getPhoneNumber() != null) doctor.setPhoneNumber(request.getPhoneNumber());
        if (request.getDateOfBirth() != null) doctor.setDateOfBirth(request.getDateOfBirth());
        if (request.getGender() != null) doctor.setGender(request.getGender());
        if (request.getAddress() != null) doctor.setAddress(request.getAddress());
        if (request.getCity() != null) doctor.setCity(request.getCity());
        if (request.getState() != null) doctor.setState(request.getState());
        if (request.getPostalCode() != null) doctor.setPostalCode(request.getPostalCode());
        if (request.getCountry() != null) doctor.setCountry(request.getCountry());
        if (request.getSpecialization() != null) doctor.setSpecialization(request.getSpecialization());
        if (request.getLicenseExpiryDate() != null) doctor.setLicenseExpiryDate(request.getLicenseExpiryDate());
        if (request.getYearsOfExperience() != null) doctor.setYearsOfExperience(request.getYearsOfExperience());
        if (request.getEducation() != null) doctor.setEducation(request.getEducation());
        if (request.getBio() != null) doctor.setBio(request.getBio());
        if (request.getLanguages() != null) doctor.setLanguages(request.getLanguages());
        if (request.getConsultationFee() != null) doctor.setConsultationFee(request.getConsultationFee());
        if (request.getProfileImageUrl() != null) doctor.setProfileImageUrl(request.getProfileImageUrl());
        if (request.getStatus() != null) doctor.setStatus(request.getStatus());
        if (request.getIsAvailable() != null) doctor.setIsAvailable(request.getIsAvailable());
        if (request.getIsAcceptingNewPatients() != null) doctor.setIsAcceptingNewPatients(request.getIsAcceptingNewPatients());

        Doctor updated = doctorRepository.save(doctor);
        return DoctorResponse.fromEntity(updated);
    }

    @Transactional
    public void deleteDoctor(UUID doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        doctor.setStatus(Doctor.DoctorStatus.INACTIVE);
        doctor.setIsAvailable(false);
        doctorRepository.save(doctor);
    }

    @Transactional
    public void updateRating(UUID doctorId, Double rating) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Integer totalReviews = doctor.getTotalReviews();
        Double currentRating = doctor.getRating();

        Double newRating = ((currentRating * totalReviews) + rating) / (totalReviews + 1);
        doctor.setRating(Math.round(newRating * 10.0) / 10.0);
        doctor.setTotalReviews(totalReviews + 1);

        doctorRepository.save(doctor);
    }

    public Long countActiveDoctors() {
        return doctorRepository.countActiveDoctors();
    }

    public Long countAvailableDoctors() {
        return doctorRepository.countAvailableDoctors();
    }

    public Map<String, Long> getDoctorsBySpecializationStats() {
        List<Object[]> results = doctorRepository.countDoctorsBySpecialization();
        return results.stream()
                .collect(Collectors.toMap(
                        row -> row[0].toString(),
                        row -> (Long) row[1]
                ));
    }

    private String generateDoctorCode() {
        long count = doctorRepository.count() + 1;
        return String.format("DOC%06d", count);
    }
}
