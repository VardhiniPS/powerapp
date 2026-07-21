package com.power.powerreading.dto;

import com.power.powerreading.entity.Reading;

public class ReadingResponse {
	private Long readingId;
	private String month;
	private String meterNumber;
	private Double previousReading;
	private Double currentReading;
	private Double unitsConsumed;
	private Double billAmount;

	public ReadingResponse(Reading reading) {
		this.readingId = reading.getReadingId();
		this.meterNumber=reading.getMeter().getMeterNumber();
		this.month = reading.getMonth();
		this.previousReading = reading.getPreviousReading();
		this.currentReading = reading.getCurrentReading();
		this.unitsConsumed = reading.getUnitsConsumed();
		this.billAmount = reading.getBillAmount();
	}

	public Long getReadingId() {
		return readingId;
	}

	public String getMonth() {
		return month;
	}
	
	public String getMeterNumber() {
		return meterNumber;
	}
	
	public Double getPreviousReading() {
		return previousReading;
	}

	public Double getCurrentReading() {
		return currentReading;
	}

	public Double getUnitsConsumed() {
		return unitsConsumed;
	}

	public Double getBillAmount() {
		return billAmount;
	}
}