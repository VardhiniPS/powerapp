package com.power.powerreading.dto;

import jakarta.validation.constraints.NotBlank;

public class MeterRequest {
	@NotBlank(message = "Meter number required")
	private String meterNumber;

	@NotBlank(message = "Meter type required")
	private String meterType;

	public String getMeterNumber() {
		return meterNumber;
	}

	public void setMeterNumber(String meterNumber) {
		this.meterNumber = meterNumber;
	}

	public String getMeterType() {
		return meterType;
	}

	public void setMeterType(String meterType) {
		this.meterType = meterType;
	}
}
