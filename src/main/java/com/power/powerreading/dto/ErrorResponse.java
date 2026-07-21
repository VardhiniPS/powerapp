package com.power.powerreading.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class ErrorResponse {
	private boolean success;

	private String message;

	private Object errors;

	private LocalDateTime timestamp;

	public ErrorResponse(String message, Object errors) {

		this.success = false;

		this.message = message;

		this.errors = errors;

		this.timestamp = LocalDateTime.now();

	}

	public boolean isSuccess() {
		return success;
	}

	public String getMessage() {
		return message;
	}

	public Object getErrors() {
		return errors;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}
}
