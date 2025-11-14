package com.dentaflow.doctorservice.repository;

import com.dentaflow.doctorservice.entity.DoctorAvailability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DoctorAvailabilityRepository extends JpaRepository<DoctorAvailability, UUID> {

    List<DoctorAvailability> findByDoctorId(UUID doctorId);

    Optional<DoctorAvailability> findByDoctorIdAndDayOfWeek(UUID doctorId, DayOfWeek dayOfWeek);

    @Query("SELECT da FROM DoctorAvailability da WHERE da.doctorId = :doctorId AND da.isAvailable = true")
    List<DoctorAvailability> findAvailableSchedulesByDoctorId(@Param("doctorId") UUID doctorId);

    @Query("SELECT da FROM DoctorAvailability da WHERE da.doctorId = :doctorId " +
            "AND da.dayOfWeek = :dayOfWeek AND da.isAvailable = true")
    Optional<DoctorAvailability> findAvailableSchedule(@Param("doctorId") UUID doctorId,
                                                       @Param("dayOfWeek") DayOfWeek dayOfWeek);

    void deleteByDoctorId(UUID doctorId);
}
