package com.power.powerreading.dto;

public class MonthlyConsumptionResponse {

	private String month;

	private Double units;

	public MonthlyConsumptionResponse() {
	}

	public MonthlyConsumptionResponse(String month, Double units) {

		this.month = month;
		this.units = units;

	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public Double getUnits() {
		return units;
	}

	public void setUnits(Double units) {
		this.units = units;
	}

}