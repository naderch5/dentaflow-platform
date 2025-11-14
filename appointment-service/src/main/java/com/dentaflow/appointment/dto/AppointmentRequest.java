package com.dentaflow.appointment.dto;

import com.dentaflow.appointment.entity.Appointment;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
public class AppointmentRequest {

    @NotNull(message = "Patient ID is required")
    private UUID patientId;

    @NotNull(message = "Doctor ID is required")
    private UUID doctorId;

    @NotNull(message = "Appointment date is required")
    @Future(message = "Appointment date must be in the future")
    private LocalDate appointmentDate;

    @NotNull(message = "Appointment time is required")
    private LocalTime appointmentTime;

    private Integer durationMinutes = 30;

    @NotNull(message = "Appointment type is required")
    private Appointment.AppointmentType appointmentType;

    private String reason;
    private String symptoms;
    private Boolean isFirstVisit = false;
    private String notes;
}
