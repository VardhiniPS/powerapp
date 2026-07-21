package com.power.powerreading.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.ReadingRequest;
import com.power.powerreading.service.ReadingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/readings")
public class ReadingController {
	private final ReadingService readingService;

	public ReadingController(ReadingService readingService) {

		this.readingService = readingService;

	}

	@PostMapping
	public ResponseEntity<ApiResponse> addReading(Authentication authentication,
			@Valid @RequestBody ReadingRequest request) {

		return ResponseEntity.ok(readingService.addReading(authentication.getName(), request));
	}

	@GetMapping("/my")
	public ResponseEntity<ApiResponse> getMyReadings(Authentication authentication) {

		return ResponseEntity.ok(readingService.getMyReadings(authentication.getName()));
	}

	@PostMapping("/upload")
	public ResponseEntity<ApiResponse> uploadReading(Authentication authentication,
			@RequestParam("image") MultipartFile image, @RequestParam Long meterId, @RequestParam String month) {
		return ResponseEntity.ok(readingService.uploadReadingImage(authentication.getName(), image, meterId, month));
	}
}