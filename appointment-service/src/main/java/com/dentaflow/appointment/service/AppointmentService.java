package com.dentaflow.appointment.service;

import com.dentaflow.appointment.dto.*;
import com.dentaflow.appointment.entity.Appointment;
import com.dentaflow.appointment.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import com.dentaflow.appointment.client.PatientClient;
import com.dentaflow.appointment.client.DoctorClient;
import com.dentaflow.appointment.client.NotificationClient;


@Service
@RequiredArgsConstructor
@Slf4j
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientClient patientClient;
    private final DoctorClient doctorClient;
    private final NotificationClient notificationClient;

    @Transactional
    public AppointmentResponse createAppointment(AppointmentRequest request) {
        log.info("Creating appointment for patient: {} with doctor: {}",
                request.getPatientId(), request.getDoctorId());

        // Check for conflicting appointments
        boolean hasConflict = appointmentRepository.existsConflictingAppointment(
                request.getDoctorId(),
                request.getAppointmentDate(),
                request.getAppointmentTime()
        );

        if (hasConflict) {
            throw new RuntimeException("Doctor already has an appointment at this time");
        }

        Appointment appointment = Appointment.builder()
                .patientId(request.getPatientId())
                .doctorId(request.getDoctorId())
                .appointmentDate(request.getAppointmentDate())
                .appointmentTime(request.getAppointmentTime())
                .durationMinutes(request.getDurationMinutes())
                .appointmentType(request.getAppointmentType())
                .reason(request.getReason())
                .symptoms(request.getSymptoms())
                .notes(request.getNotes())
                .isFirstVisit(request.getIsFirstVisit())
                .status(Appointment.AppointmentStatus.SCHEDULED)
                .build();

        Appointment saved = appointmentRepository.save(appointment);
        log.info("Appointment created with ID: {}", saved.getAppointmentId());

        return AppointmentResponse.fromEntity(saved);
    }

    public AppointmentResponse getAppointmentById(UUID appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        return AppointmentResponse.fromEntity(appointment);
    }

    public Page<AppointmentResponse> getAllAppointments(Pageable pageable) {
        return appointmentRepository.findAll(pageable)
                .map(AppointmentResponse::fromEntity);
    }

    public Page<AppointmentResponse> getPatientAppointments(UUID patientId, Pageable pageable) {
        return appointmentRepository.findByPatientId(patientId, pageable)
                .map(AppointmentResponse::fromEntity);
    }

    public List<AppointmentResponse> getPatientAppointmentHistory(UUID patientId) {
        return appointmentRepository.findByPatientIdOrderByAppointmentDateDesc(patientId)
                .stream()
                .map(AppointmentResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public Page<AppointmentResponse> getDoctorAppointments(UUID doctorId, Pageable pageable) {
        return appointmentRepository.findByDoctorId(doctorId, pageable)
                .map(AppointmentResponse::fromEntity);
    }

    public List<AppointmentResponse> getDoctorAppointmentsByDate(UUID doctorId, LocalDate date) {
        return appointmentRepository.findByDoctorIdAndAppointmentDate(doctorId, date)
                .stream()
                .map(AppointmentResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public Page<AppointmentResponse> getUpcomingAppointments(Pageable pageable) {
        return appointmentRepository.findUpcomingAppointments(LocalDate.now(), pageable)
                .map(AppointmentResponse::fromEntity);
    }

    public List<AppointmentResponse> getPatientUpcomingAppointments(UUID patientId) {
        return appointmentRepository.findPatientUpcomingAppointments(patientId, LocalDate.now())
                .stream()
                .map(AppointmentResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional
    public AppointmentResponse updateAppointment(UUID appointmentId, AppointmentUpdateRequest request) {
        log.info("Updating appointment: {}", appointmentId);

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        if (request.getAppointmentDate() != null) {
            appointment.setAppointmentDate(request.getAppointmentDate());
        }
        if (request.getAppointmentTime() != null) {
            appointment.setAppointmentTime(request.getAppointmentTime());
        }
        if (request.getDurationMinutes() != null) {
            appointment.setDurationMinutes(request.getDurationMinutes());
        }
        if (request.getAppointmentType() != null) {
            appointment.setAppointmentType(request.getAppointmentType());
        }
        if (request.getStatus() != null) {
            appointment.setStatus(request.getStatus());
        }
        if (request.getReason() != null) {
            appointment.setReason(request.getReason());
        }
        if (request.getNotes() != null) {
            appointment.setNotes(request.getNotes());
        }
        if (request.getSymptoms() != null) {
            appointment.setSymptoms(request.getSymptoms());
        }

        Appointment updated = appointmentRepository.save(appointment);
        return AppointmentResponse.fromEntity(updated);
    }

    @Transactional
    public void cancelAppointment(UUID appointmentId, String reason, String cancelledBy) {
        log.info("Cancelling appointment: {}", appointmentId);

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(Appointment.AppointmentStatus.CANCELLED);
        appointment.setCancelledReason(reason);
        appointment.setCancelledBy(cancelledBy);
        appointment.setCancelledAt(LocalDateTime.now());

        appointmentRepository.save(appointment);
        log.info("Appointment cancelled: {}", appointmentId);
    }

    @Transactional
    public void confirmAppointment(UUID appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(Appointment.AppointmentStatus.CONFIRMED);
        appointmentRepository.save(appointment);
    }

    @Transactional
    public void completeAppointment(UUID appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(Appointment.AppointmentStatus.COMPLETED);
        appointment.setCompletedAt(LocalDateTime.now());
        appointmentRepository.save(appointment);
    }

    @Transactional
    public void markAsNoShow(UUID appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(Appointment.AppointmentStatus.NO_SHOW);
        appointmentRepository.save(appointment);
    }

    public Long countAppointmentsByStatus(Appointment.AppointmentStatus status) {
        return appointmentRepository.countByStatus(status);
    }

    public Long countAppointmentsByDate(LocalDate date) {
        return appointmentRepository.countByDate(date);
    }
}
