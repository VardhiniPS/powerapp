package com.power.powerreading.dto;

import com.power.powerreading.entity.Meter;

public class MeterResponse {
	private Long meterId;

	private String meterNumber;

	private String meterType;

	private String status;

	public MeterResponse(Meter meter) {

		this.meterId = meter.getMeterId();

		this.meterNumber = meter.getMeterNumber();

		this.meterType = meter.getMeterType();

		this.status = meter.getStatus().name();

	}

	public Long getMeterId() {
		return meterId;
	}

	public String getMeterNumber() {
		return meterNumber;
	}

	public String getMeterType() {
		return meterType;
	}

	public String getStatus() {
		return status;
	}
}
