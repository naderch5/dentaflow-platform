package com.dentaflow.billingservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class InvoiceRequest {
    @NotNull private UUID patientId;
    @NotNull private LocalDate invoiceDate;
    private LocalDate dueDate;
    private Double tax = 0.0;
    private Double discount = 0.0;
    private String notes;
}
