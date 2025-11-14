package com.dentaflow.appointment.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.UUID;

@FeignClient(name = "patient-service", path = "/api/patients")
public interface PatientClient {
    @GetMapping("/{patientId}")
    Object getPatientById(@PathVariable("patientId") UUID patientId);
}
