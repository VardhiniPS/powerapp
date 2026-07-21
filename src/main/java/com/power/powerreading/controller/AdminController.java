package com.power.powerreading.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.power.powerreading.dto.AdminUpdateUserRequest;
import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.MeterRequest;
import com.power.powerreading.dto.UpdateStatusRequest;
import com.power.powerreading.service.AdminUserService;
import com.power.powerreading.service.BillingService;
import com.power.powerreading.service.MeterService;
import com.power.powerreading.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

	private final AdminUserService adminUserService;

	private final MeterService meterService;

	private final BillingService billingService;

	private final UserService userService;

	private static final Logger log = LoggerFactory.getLogger(AdminController.class);

	public AdminController(AdminUserService adminUserService, MeterService meterService, BillingService billingService,
			UserService userService) {

		this.adminUserService = adminUserService;
		this.meterService = meterService;
		this.billingService = billingService;
		this.userService = userService;

	}

//	@GetMapping
//	public ResponseEntity<ApiResponse> getAllUsers(@RequestParam(required = false) String search, Pageable pageable) {
//
//		log.info("Admin fetching users. Search: {}", search);
//
//		return ResponseEntity.ok(adminUserService.getAllUsers(search, pageable));
//
//	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse> getUserById(@PathVariable Long id) {

		log.info("Admin fetching user by id: {}", id);

		return ResponseEntity.ok(adminUserService.getUserById(id));

	}

	@GetMapping("/users")
	public ResponseEntity<ApiResponse> getUsers(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "fullName") String sortBy) {

		log.info("Admin user pagination request page={}, size={}, sortBy={}", page, size, sortBy);

		return ResponseEntity.ok(userService.getAllUsers(page, size, sortBy));

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long id) {

		log.warn("Admin deleting user id: {}", id);

		return ResponseEntity.ok(adminUserService.deleteUser(id));

	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse> updateUser(@PathVariable Long id,
			@Valid @RequestBody AdminUpdateUserRequest request) {

		log.info("Admin updating user id: {}", id);

		return ResponseEntity.ok(adminUserService.updateUser(id, request));

	}

	@PatchMapping("/{id}/status")
	public ResponseEntity<ApiResponse> updateStatus(@PathVariable Long id,
			@Valid @RequestBody UpdateStatusRequest request) {

		log.info("Admin updating status for user id: {}", id);

		return ResponseEntity.ok(adminUserService.updateUserStatus(id, request));

	}

	@PostMapping("/{userId}/meter")
	public ResponseEntity<ApiResponse> assignMeter(@PathVariable Long userId,
			@Valid @RequestBody MeterRequest request) {

		log.info("Assigning meter to user id: {}", userId);

		return ResponseEntity.ok(meterService.assignMeter(userId, request));

	}

	@PostMapping("/bills/{readingId}")
	public ResponseEntity<ApiResponse> generateBill(@PathVariable Long readingId) {

		log.info("Generating bill for reading id: {}", readingId);

		return ResponseEntity.ok(billingService.generateBill(readingId));

	}

}