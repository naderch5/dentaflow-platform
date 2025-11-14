package com.dentaflow.appointment.controller;

import com.dentaflow.appointment.dto.DoctorScheduleRequest;
import com.dentaflow.appointment.dto.DoctorScheduleResponse;
import com.dentaflow.appointment.service.DoctorScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/schedules")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DoctorScheduleController {

    private final DoctorScheduleService scheduleService;

    @PostMapping
    public ResponseEntity<DoctorScheduleResponse> createSchedule(
            @Valid @RequestBody DoctorScheduleRequest request
    ) {
        DoctorScheduleResponse response = scheduleService.createSchedule(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<DoctorScheduleResponse>> getDoctorSchedules(
            @PathVariable UUID doctorId
    ) {
        List<DoctorScheduleResponse> schedules = scheduleService.getDoctorSchedules(doctorId);
        return ResponseEntity.ok(schedules);
    }

    @GetMapping("/doctor/{doctorId}/available")
    public ResponseEntity<List<DoctorScheduleResponse>> getAvailableSchedules(
            @PathVariable UUID doctorId
    ) {
        List<DoctorScheduleResponse> schedules = scheduleService.getAvailableSchedules(doctorId);
        return ResponseEntity.ok(schedules);
    }

    @GetMapping("/doctor/{doctorId}/day/{dayOfWeek}")
    public ResponseEntity<?> getScheduleForDay(
            @PathVariable UUID doctorId,
            @PathVariable DayOfWeek dayOfWeek
    ) {
        try {
            DoctorScheduleResponse schedule = scheduleService.getScheduleForDay(doctorId, dayOfWeek);
            return ResponseEntity.ok(schedule);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{scheduleId}")
    public ResponseEntity<?> deleteSchedule(@PathVariable UUID scheduleId) {
        scheduleService.deleteSchedule(scheduleId);
        return ResponseEntity.ok(Map.of("message", "Schedule deleted successfully"));
    }
}
