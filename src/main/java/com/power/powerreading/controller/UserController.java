package com.power.powerreading.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.UpdateProfileRequest;
import com.power.powerreading.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;

	private static final Logger log = LoggerFactory.getLogger(UserController.class);

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/profile")
	public ResponseEntity<ApiResponse> getProfile(Authentication authentication) {

		String email = authentication.getName();

		log.info("Get profile request for user: {}", email);

		ApiResponse response = userService.getUserProfile(email);

		return ResponseEntity.ok(response);

	}

	@PutMapping("/profile")
	public ResponseEntity<ApiResponse> updateProfile(Authentication authentication,
			@Valid @RequestBody UpdateProfileRequest request) {

		String email = authentication.getName();

		log.info("Update profile request for user: {}", email);

		ApiResponse response = userService.updateUserProfile(email, request);

		log.info("Profile update completed for user: {}", email);

		return ResponseEntity.ok(response);

	}

}