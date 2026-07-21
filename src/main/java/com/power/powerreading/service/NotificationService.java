package com.power.powerreading.service;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.entity.NotificationType;
import com.power.powerreading.entity.User;

public interface NotificationService {

	void sendNotification(User user,String message,NotificationType type);

    ApiResponse getMyNotifications(String email);

	ApiResponse getMyNotifications();

	ApiResponse markAsRead(Long id);

	void createNotification(Long userId, String message);
}
