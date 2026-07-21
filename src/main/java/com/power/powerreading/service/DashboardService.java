package com.power.powerreading.service;

import com.power.powerreading.dto.ApiResponse;

public interface DashboardService {
	ApiResponse getUserDashboard(String email);

	ApiResponse getAdminDashboard();
}
