package com.power.powerreading.dto;

import java.time.LocalDateTime;

import com.power.powerreading.entity.Notification;

public class NotificationResponse {
	private Long notificationId;

	private String message;

	private String type;

	private boolean readStatus;
	
	private LocalDateTime createdDate;

	public NotificationResponse(Notification notification) {

		this.notificationId = notification.getNotificationId();

		this.message = notification.getMessage();

		this.type = notification.getType().name();

		this.readStatus = notification.isReadStatus();
		
		this.createdDate = notification.getCreatedDate();

	}

	public Long getNotificationId() {
		return notificationId;
	}

	public String getMessage() {
		return message;
	}

	public String getType() {
		return type;
	}

	public boolean isReadStatus() {
		return readStatus;
	}
	public LocalDateTime getCreatedDate() {
		return createdDate;
	}
}
