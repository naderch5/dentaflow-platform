package com.dentaflow.appointment.service;

import com.dentaflow.appointment.dto.DoctorScheduleRequest;
import com.dentaflow.appointment.dto.DoctorScheduleResponse;
import com.dentaflow.appointment.entity.DoctorSchedule;
import com.dentaflow.appointment.repository.DoctorScheduleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DoctorScheduleService {

    private final DoctorScheduleRepository scheduleRepository;

    @Transactional
    public DoctorScheduleResponse createSchedule(DoctorScheduleRequest request) {
        log.info("Creating schedule for doctor: {} on {}",
                request.getDoctorId(), request.getDayOfWeek());

        DoctorSchedule schedule = DoctorSchedule.builder()
                .doctorId(request.getDoctorId())
                .dayOfWeek(request.getDayOfWeek())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .isAvailable(request.getIsAvailable())
                .slotDurationMinutes(request.getSlotDurationMinutes())
                .build();

        DoctorSchedule saved = scheduleRepository.save(schedule);
        return DoctorScheduleResponse.fromEntity(saved);
    }

    public List<DoctorScheduleResponse> getDoctorSchedules(UUID doctorId) {
        return scheduleRepository.findByDoctorId(doctorId)
                .stream()
                .map(DoctorScheduleResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public List<DoctorScheduleResponse> getAvailableSchedules(UUID doctorId) {
        return scheduleRepository.findAvailableSchedulesByDoctorId(doctorId)
                .stream()
                .map(DoctorScheduleResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public DoctorScheduleResponse getScheduleForDay(UUID doctorId, DayOfWeek dayOfWeek) {
        return scheduleRepository.findAvailableSchedule(doctorId, dayOfWeek)
                .map(DoctorScheduleResponse::fromEntity)
                .orElseThrow(() -> new RuntimeException("No schedule found for this day"));
    }

    @Transactional
    public void deleteSchedule(UUID scheduleId) {
        scheduleRepository.deleteById(scheduleId);
    }
}
