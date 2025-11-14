package com.dentaflow.billingservice.controller;

import com.dentaflow.billingservice.dto.InvoiceRequest;
import com.dentaflow.billingservice.dto.InvoiceResponse;
import com.dentaflow.billingservice.service.BillingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/billing")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BillingController {

    private final BillingService billingService;

    @PostMapping("/invoices")
    public ResponseEntity<?> createInvoice(@Valid @RequestBody InvoiceRequest request) {
        try {
            InvoiceResponse response = billingService.createInvoice(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/invoices/{invoiceId}")
    public ResponseEntity<?> getInvoiceById(@PathVariable UUID invoiceId) {
        try {
            InvoiceResponse response = billingService.getInvoiceById(invoiceId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/invoices")
    public ResponseEntity<Page<InvoiceResponse>> getAllInvoices(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<InvoiceResponse> invoices = billingService.getAllInvoices(pageable);
        return ResponseEntity.ok(invoices);
    }

    @GetMapping("/invoices/patient/{patientId}")
    public ResponseEntity<Page<InvoiceResponse>> getPatientInvoices(
            @PathVariable UUID patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<InvoiceResponse> invoices = billingService.getPatientInvoices(patientId, pageable);
        return ResponseEntity.ok(invoices);
    }

    @GetMapping("/stats/outstanding")
    public ResponseEntity<Map<String, Double>> getTotalOutstanding() {
        Double total = billingService.getTotalOutstanding();
        return ResponseEntity.ok(Map.of("totalOutstanding", total != null ? total : 0.0));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Billing Service is running!");
    }
}
