package com.dentaflow.appointment.repository;

import com.dentaflow.appointment.entity.AppointmentTimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface AppointmentTimeSlotRepository extends JpaRepository<AppointmentTimeSlot, UUID> {

    List<AppointmentTimeSlot> findByDoctorIdAndSlotDate(UUID doctorId, LocalDate slotDate);

    @Query("SELECT ats FROM AppointmentTimeSlot ats WHERE ats.doctorId = :doctorId " +
            "AND ats.slotDate = :slotDate AND ats.isAvailable = true")
    List<AppointmentTimeSlot> findAvailableSlots(@Param("doctorId") UUID doctorId,
                                                 @Param("slotDate") LocalDate slotDate);

    @Query("SELECT ats FROM AppointmentTimeSlot ats WHERE ats.doctorId = :doctorId " +
            "AND ats.slotDate BETWEEN :startDate AND :endDate AND ats.isAvailable = true")
    List<AppointmentTimeSlot> findAvailableSlotsByDateRange(@Param("doctorId") UUID doctorId,
                                                            @Param("startDate") LocalDate startDate,
                                                            @Param("endDate") LocalDate endDate);

    void deleteByDoctorIdAndSlotDateBefore(UUID doctorId, LocalDate date);
}
