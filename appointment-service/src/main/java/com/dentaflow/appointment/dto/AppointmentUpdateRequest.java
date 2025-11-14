package com.dentaflow.appointment.dto;

import com.dentaflow.appointment.entity.Appointment;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AppointmentUpdateRequest {

    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private Integer durationMinutes;
    private Appointment.AppointmentType appointmentType;
    private Appointment.AppointmentStatus status;
    private String reason;
    private String notes;
    private String symptoms;
}
