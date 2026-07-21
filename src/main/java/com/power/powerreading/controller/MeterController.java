package com.power.powerreading.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.service.MeterService;

@RestController
@RequestMapping("/api/meters")
public class MeterController {

	private final MeterService meterService;

	public MeterController(MeterService meterService) {
		this.meterService = meterService;
	}

	@GetMapping("/my")
	public ResponseEntity<ApiResponse> getMyMeters(Authentication authentication) {

		return ResponseEntity.ok(meterService.getMyMeters(authentication.getName()));
	}
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse> getMeterById(@PathVariable Long id, Authentication authentication) {

		return ResponseEntity.ok(meterService.getMeterById(id, authentication.getName()));

	}
}