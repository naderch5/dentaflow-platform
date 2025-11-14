package com.dentaflow.appointment.repository;

import com.dentaflow.appointment.entity.DoctorSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DoctorScheduleRepository extends JpaRepository<DoctorSchedule, UUID> {

    List<DoctorSchedule> findByDoctorId(UUID doctorId);

    Optional<DoctorSchedule> findByDoctorIdAndDayOfWeek(UUID doctorId, DayOfWeek dayOfWeek);

    @Query("SELECT ds FROM DoctorSchedule ds WHERE ds.doctorId = :doctorId AND ds.isAvailable = true")
    List<DoctorSchedule> findAvailableSchedulesByDoctorId(@Param("doctorId") UUID doctorId);

    @Query("SELECT ds FROM DoctorSchedule ds WHERE ds.doctorId = :doctorId " +
            "AND ds.dayOfWeek = :dayOfWeek AND ds.isAvailable = true")
    Optional<DoctorSchedule> findAvailableSchedule(@Param("doctorId") UUID doctorId,
                                                   @Param("dayOfWeek") DayOfWeek dayOfWeek);
}
