package com.power.powerreading.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
	private final NotificationService notificationService;
	
	public NotificationController(NotificationService notificationService) {
		this.notificationService = notificationService;
	}
	
	@GetMapping
	public ResponseEntity<ApiResponse> getNotifications(Authentication authentication) {

		return ResponseEntity.ok(notificationService.getMyNotifications(authentication.getName()));

	}

	@PatchMapping("/{id}")
	public ResponseEntity<ApiResponse> markRead(@PathVariable Long id) {

		return ResponseEntity.ok(notificationService.markAsRead(id));

	}
}
