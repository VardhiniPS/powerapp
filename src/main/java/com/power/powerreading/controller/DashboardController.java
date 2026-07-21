package com.power.powerreading.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.service.DashboardService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

	private final DashboardService dashboardService;

	public DashboardController(DashboardService dashboardService) {

		this.dashboardService = dashboardService;

	}

	@GetMapping("/user")
	public ResponseEntity<ApiResponse> userDashboard(Authentication authentication) {

		return ResponseEntity.ok(dashboardService.getUserDashboard(authentication.getName()));

	}

	@GetMapping("/admin")
	public ResponseEntity<ApiResponse> adminDashboard() {

		return ResponseEntity.ok(dashboardService.getAdminDashboard());

	}

}