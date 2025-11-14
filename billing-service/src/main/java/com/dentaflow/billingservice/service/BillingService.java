package com.dentaflow.billingservice.service;

import com.dentaflow.billingservice.dto.InvoiceRequest;
import com.dentaflow.billingservice.dto.InvoiceResponse;
import com.dentaflow.billingservice.entity.Invoice;
import com.dentaflow.billingservice.repository.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class BillingService {

    private final InvoiceRepository invoiceRepository;

    @Transactional
    public InvoiceResponse createInvoice(InvoiceRequest request) {
        log.info("Creating invoice for patient: {}", request.getPatientId());

        String invoiceNumber = generateInvoiceNumber();

        Invoice invoice = Invoice.builder()
                .patientId(request.getPatientId())
                .invoiceNumber(invoiceNumber)
                .invoiceDate(request.getInvoiceDate())
                .dueDate(request.getDueDate())
                .tax(request.getTax())
                .discount(request.getDiscount())
                .notes(request.getNotes())
                .status(Invoice.InvoiceStatus.DRAFT)
                .build();

        Invoice saved = invoiceRepository.save(invoice);
        log.info("Invoice created: {}", saved.getInvoiceNumber());

        return InvoiceResponse.fromEntity(saved);
    }

    public InvoiceResponse getInvoiceById(UUID invoiceId) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        return InvoiceResponse.fromEntity(invoice);
    }

    public Page<InvoiceResponse> getAllInvoices(Pageable pageable) {
        return invoiceRepository.findAll(pageable)
                .map(InvoiceResponse::fromEntity);
    }

    public Page<InvoiceResponse> getPatientInvoices(UUID patientId, Pageable pageable) {
        return invoiceRepository.findByPatientId(patientId, pageable)
                .map(InvoiceResponse::fromEntity);
    }

    public Double getTotalOutstanding() {
        return invoiceRepository.getTotalOutstanding();
    }

    private String generateInvoiceNumber() {
        long count = invoiceRepository.count() + 1;
        return String.format("INV%06d", count);
    }
}
