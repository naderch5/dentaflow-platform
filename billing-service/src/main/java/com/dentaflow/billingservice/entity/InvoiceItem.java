package com.dentaflow.billingservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Entity
@Table(name = "invoice_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvoiceItem {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "item_id")
    private UUID itemId;

    @Column(name = "invoice_id", nullable = false)
    private UUID invoiceId;

    @Column(name = "treatment_id")
    private UUID treatmentId;

    @Column(nullable = false, length = 200)
    private String description;

    @Column(name = "quantity")
    private Integer quantity = 1;

    @Column(name = "unit_price")
    private Double unitPrice = 0.0;

    @Column(name = "line_total")
    private Double lineTotal = 0.0;
}
