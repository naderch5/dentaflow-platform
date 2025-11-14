package com.dentaflow.analyticsservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RevenueReport {
    private LocalDate startDate;
    private LocalDate endDate;
    private Double totalRevenue;
    private Double totalPaid;
    private Double totalOutstanding;
    private Integer totalInvoices;
    private Integer paidInvoices;
    private Integer unpaidInvoices;
}
