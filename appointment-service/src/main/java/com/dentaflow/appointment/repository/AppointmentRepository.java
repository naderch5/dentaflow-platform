package com.dentaflow.appointment.repository;

import com.dentaflow.appointment.entity.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {

    // Find by Patient
    Page<Appointment> findByPatientId(UUID patientId, Pageable pageable);

    List<Appointment> findByPatientIdOrderByAppointmentDateDesc(UUID patientId);

    // Find by Doctor
    Page<Appointment> findByDoctorId(UUID doctorId, Pageable pageable);

    List<Appointment> findByDoctorIdAndAppointmentDate(UUID doctorId, LocalDate date);

    // Find by Status
    Page<Appointment> findByStatus(Appointment.AppointmentStatus status, Pageable pageable);

    // Find by Date Range
    @Query("SELECT a FROM Appointment a WHERE a.appointmentDate BETWEEN :startDate AND :endDate")
    List<Appointment> findByDateRange(@Param("startDate") LocalDate startDate,
                                      @Param("endDate") LocalDate endDate);

    // Find upcoming appointments
    @Query("SELECT a FROM Appointment a WHERE a.appointmentDate >= :today AND a.status = 'SCHEDULED'")
    Page<Appointment> findUpcomingAppointments(@Param("today") LocalDate today, Pageable pageable);

    // Find doctor's appointments for a specific date
    @Query("SELECT a FROM Appointment a WHERE a.doctorId = :doctorId AND a.appointmentDate = :date AND a.status IN ('SCHEDULED', 'CONFIRMED')")
    List<Appointment> findDoctorAppointmentsByDate(@Param("doctorId") UUID doctorId,
                                                   @Param("date") LocalDate date);

    // Check for conflicts
    @Query("SELECT COUNT(a) > 0 FROM Appointment a WHERE a.doctorId = :doctorId " +
            "AND a.appointmentDate = :date AND a.appointmentTime = :time " +
            "AND a.status IN ('SCHEDULED', 'CONFIRMED', 'IN_PROGRESS')")
    boolean existsConflictingAppointment(@Param("doctorId") UUID doctorId,
                                         @Param("date") LocalDate date,
                                         @Param("time") java.time.LocalTime time);

    // Find patient's upcoming appointments
    @Query("SELECT a FROM Appointment a WHERE a.patientId = :patientId " +
            "AND a.appointmentDate >= :today AND a.status IN ('SCHEDULED', 'CONFIRMED')")
    List<Appointment> findPatientUpcomingAppointments(@Param("patientId") UUID patientId,
                                                      @Param("today") LocalDate today);

    // Statistics
    @Query("SELECT COUNT(a) FROM Appointment a WHERE a.status = :status")
    Long countByStatus(@Param("status") Appointment.AppointmentStatus status);

    @Query("SELECT COUNT(a) FROM Appointment a WHERE a.appointmentDate = :date")
    Long countByDate(@Param("date") LocalDate date);

    @Query("SELECT COUNT(a) FROM Appointment a WHERE a.doctorId = :doctorId " +
            "AND a.appointmentDate BETWEEN :startDate AND :endDate")
    Long countDoctorAppointmentsByDateRange(@Param("doctorId") UUID doctorId,
                                            @Param("startDate") LocalDate startDate,
                                            @Param("endDate") LocalDate endDate);
}
