package com.power.powerreading.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.service.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

	private final ReportService reportService;

	public ReportController(ReportService reportService) {
		this.reportService = reportService;
	}

	@GetMapping("/consumption")
	public ResponseEntity<ApiResponse> consumption() {
		return ResponseEntity.ok(reportService.getMonthlyConsumption());
	}

	@GetMapping("/billing")
	public ResponseEntity<ApiResponse> billing() {
		return ResponseEntity.ok(reportService.getBillingReport());
	}

	@GetMapping("/revenue")
	public ResponseEntity<ApiResponse> revenue() {
		return ResponseEntity.ok(reportService.getAdminRevenueReport());
	}
}