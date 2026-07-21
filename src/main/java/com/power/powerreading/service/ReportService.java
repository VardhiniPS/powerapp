package com.power.powerreading.service;

import com.power.powerreading.dto.ApiResponse;

public interface ReportService {
    ApiResponse getMonthlyConsumption();
    ApiResponse getBillingReport();
    ApiResponse getAdminRevenueReport();
}