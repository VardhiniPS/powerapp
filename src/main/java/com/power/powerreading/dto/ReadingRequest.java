package com.power.powerreading.dto;

import jakarta.validation.constraints.NotNull;

public class ReadingRequest {
	@NotNull(message = "Meter id required")
	private Long meterId;

//	@NotNull(message = "Previous reading required")
//	private Double previousReading;

	@NotNull(message = "Current reading required")
	private Double currentReading;

	@NotNull(message = "Month required")
	private String month;

	public Long getMeterId() {
		return meterId;
	}

	public void setMeterId(Long meterId) {
		this.meterId = meterId;
	}

//	public Double getPreviousReading() {
//		return previousReading;
//	}

//	public void setPreviousReading(Double previousReading) {
//		this.previousReading = previousReading;
//	}

	public Double getCurrentReading() {
		return currentReading;
	}

	public void setCurrentReading(Double currentReading) {
		this.currentReading = currentReading;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}
}