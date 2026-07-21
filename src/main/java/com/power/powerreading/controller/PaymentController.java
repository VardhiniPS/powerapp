package com.power.powerreading.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.PaymentRequest;
import com.power.powerreading.service.PaymentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin
public class PaymentController {
	
	@Autowired
	private PaymentService paymentService;

	public PaymentController(PaymentService paymentService) {

		this.paymentService = paymentService;
	}

	@PostMapping("/{billId}")
	public ResponseEntity<ApiResponse> payBill(Authentication authentication, @PathVariable Long billId,
			@Valid @RequestBody PaymentRequest request) {

		return ResponseEntity.ok(paymentService.payBill(authentication.getName(), billId, request));
	}

	@GetMapping("/my")
	public ResponseEntity<ApiResponse> paymentHistory(Authentication authentication) {

		return ResponseEntity.ok(paymentService.getPaymentHistory(authentication.getName()));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse> getPaymentById(Authentication authentication, @PathVariable Long id) {

		return ResponseEntity.ok(paymentService.getPaymentById(authentication.getName(), id));
	}
}
