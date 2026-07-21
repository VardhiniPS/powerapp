package com.power.powerreading.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.service.BillingService;

@RestController
@RequestMapping("/api/admin")
public class AdminBillingController {
	private final BillingService billingService;

	public AdminBillingController(BillingService billingService) {

		this.billingService = billingService;

	}

	@GetMapping("/bills")
	public ResponseEntity<ApiResponse> getBills() {

		return ResponseEntity.ok(billingService.getAllBills());

	}

	@GetMapping("/bills/status/{status}")
	public ResponseEntity<ApiResponse> getBillsByStatus(@PathVariable String status) {

		return ResponseEntity.ok(billingService.getBillsByStatus(status));

	}

	@GetMapping("/reports/billing")
	public ResponseEntity<ApiResponse> billingReport() {

		return ResponseEntity.ok(billingService.getBillingReport());

	}

}
