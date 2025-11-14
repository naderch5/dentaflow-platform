package com.dentaflow.analyticsservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStats {
    private Long totalPatients;
    private Long totalDoctors;
    private Long totalAppointments;
    private Long todayAppointments;
    private Long upcomingAppointments;
    private Double totalRevenue;
    private Double monthlyRevenue;
    private Double outstandingBalance;
    private Long completedTreatments;
    private Long activeTreatments;
}
