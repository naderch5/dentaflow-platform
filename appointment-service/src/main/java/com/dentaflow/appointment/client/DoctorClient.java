package com.dentaflow.appointment.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.UUID;

@FeignClient(name = "doctor-service", path = "/api/doctors")
public interface DoctorClient {
    @GetMapping("/{doctorId}")
    Object getDoctorById(@PathVariable("doctorId") UUID doctorId);
}
