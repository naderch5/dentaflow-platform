package com.dentaflow.analyticsservice.service;

import com.dentaflow.analyticsservice.dto.DashboardStats;
import com.dentaflow.analyticsservice.dto.RevenueReport;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDate;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AnalyticsService {

    private final RestTemplate restTemplate = new RestTemplate();

    public DashboardStats getDashboardStats() {
        log.info("Fetching dashboard statistics");

        // Fetch data from other services
        Long totalPatients = getTotalPatients();
        Long totalDoctors = getTotalDoctors();
        Long totalAppointments = getTotalAppointments();
        Double totalRevenue = getTotalRevenue();
        Double outstandingBalance = getOutstandingBalance();

        return DashboardStats.builder()
                .totalPatients(totalPatients)
                .totalDoctors(totalDoctors)
                .totalAppointments(totalAppointments)
                .todayAppointments(0L) // Can be implemented
                .upcomingAppointments(0L) // Can be implemented
                .totalRevenue(totalRevenue)
                .monthlyRevenue(0.0) // Can be implemented
                .outstandingBalance(outstandingBalance)
                .completedTreatments(0L) // Can be implemented
                .activeTreatments(0L) // Can be implemented
                .build();
    }

    public RevenueReport getRevenueReport(LocalDate startDate, LocalDate endDate) {
        log.info("Generating revenue report from {} to {}", startDate, endDate);

        return RevenueReport.builder()
                .startDate(startDate)
                .endDate(endDate)
                .totalRevenue(0.0)
                .totalPaid(0.0)
                .totalOutstanding(0.0)
                .totalInvoices(0)
                .paidInvoices(0)
                .unpaidInvoices(0)
                .build();
    }

    private Long getTotalPatients() {
        try {
            String url = "http://localhost:8082/api/patients/stats/total";
            Map response = restTemplate.getForObject(url, Map.class);
            return response != null ? ((Number) response.get("totalPatients")).longValue() : 0L;
        } catch (Exception e) {
            log.error("Failed to fetch patient stats: {}", e.getMessage());
            return 0L;
        }
    }

    private Long getTotalDoctors() {
        try {
            String url = "http://localhost:8084/api/doctors/stats/active";
            Map response = restTemplate.getForObject(url, Map.class);
            return response != null ? ((Number) response.get("activeDoctor")).longValue() : 0L;
        } catch (Exception e) {
            log.error("Failed to fetch doctor stats: {}", e.getMessage());
            return 0L;
        }
    }

    private Long getTotalAppointments() {
        try {
            String url = "http://localhost:8083/api/appointments/stats/total";
            Map response = restTemplate.getForObject(url, Map.class);
            return response != null ? ((Number) response.get("totalAppointments")).longValue() : 0L;
        } catch (Exception e) {
            log.error("Failed to fetch appointment stats: {}", e.getMessage());
            return 0L;
        }
    }

    private Double getTotalRevenue() {
        // Implement call to billing service
        return 0.0;
    }

    private Double getOutstandingBalance() {
        try {
            String url = "http://localhost:8086/api/billing/stats/outstanding";
            Map response = restTemplate.getForObject(url, Map.class);
            return response != null ? ((Number) response.get("totalOutstanding")).doubleValue() : 0.0;
        } catch (Exception e) {
            log.error("Failed to fetch outstanding balance: {}", e.getMessage());
            return 0.0;
        }
    }
}
