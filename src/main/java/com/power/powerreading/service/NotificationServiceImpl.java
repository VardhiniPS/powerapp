package com.power.powerreading.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.NotificationResponse;
import com.power.powerreading.entity.Notification;
import com.power.powerreading.entity.NotificationType;
import com.power.powerreading.entity.User;
import com.power.powerreading.exception.ResourceNotFoundException;
import com.power.powerreading.repository.NotificationRepository;
import com.power.powerreading.repository.UserRepository;

@Service
public class NotificationServiceImpl implements NotificationService {

	private final NotificationRepository notificationRepository;

	private final UserRepository userRepository;

	public NotificationServiceImpl(NotificationRepository notificationRepository,UserRepository userRepository) {

		this.notificationRepository = notificationRepository;

		this.userRepository = userRepository;

	}
	

	@Override
	public ApiResponse getMyNotifications() {

		User user = getCurrentUser();

		List<NotificationResponse> list = notificationRepository.findByUserOrderByCreatedDateDesc(user).stream()
				.map(NotificationResponse::new).toList();

		return new ApiResponse(true, "Notifications fetched", list);

	}

	private User getCurrentUser() {

		String email = SecurityContextHolder.getContext().getAuthentication().getName();

		return userRepository.findByEmail(email).orElseThrow();

	}


	@Override
	public void sendNotification(User user,String message,NotificationType type) {

		Notification notification = new Notification();

		notification.setUser(user);

		notification.setMessage(message);

		notification.setType(type);

		notificationRepository.save(notification);

	}

	@Override
	public ApiResponse getMyNotifications(String email) {

		User user = userRepository.findByEmail(email).orElseThrow();

		List<NotificationResponse> notifications = notificationRepository.findByUserOrderByCreatedDateDesc(user)
				.stream().map(NotificationResponse::new).toList();

		return new ApiResponse(true,"Notifications fetched successfully",notifications);

	}
	
	@Override
	public ApiResponse markAsRead(Long id) {

		Notification notification = notificationRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Notification not found"));

		notification.setReadStatus(true);

		notificationRepository.save(notification);

		return new ApiResponse(true, "Notification marked as read", null);

	}

	@Override
	public void createNotification(Long userId, String message) {

		User user = userRepository.findById(userId).orElseThrow();

		Notification notification = new Notification();

		notification.setCreatedDate(LocalDateTime.now());

		notification.setReadStatus(false);

		notificationRepository.save(notification);

	}
}
