package com.power.powerreading.dto;

import java.util.List;

public class UserDashboardResponse {
	private String userName;
	private String email;
	private String meterNumber;
	private Double latestReading;
	private Double currentBill;
	private String billStatus;
	private Double totalConsumption;
	private Long totalPayments;
	private List<MonthlyConsumptionResponse> monthlyConsumption;
	private List<MonthlyBillResponse> monthlyBills;

	public UserDashboardResponse(String userName, String email, String meterNumber, Double latestReading,
			Double currentBill, String billStatus, Double totalConsumption, Long totalPayments, List<MonthlyConsumptionResponse> monthlyConsumption,
			List<MonthlyBillResponse> monthlyBills) {
		this.userName = userName;
		this.email = email;
		this.meterNumber = meterNumber;
		this.latestReading = latestReading;
		this.currentBill = currentBill;
		this.billStatus = billStatus;
		this.totalConsumption = totalConsumption;
		this.totalPayments = totalPayments;
		this.monthlyConsumption = monthlyConsumption;
		this.monthlyBills = monthlyBills;
	}

	public String getUserName() {
		return userName;
	}

	public String getEmail() {
		return email;
	}

	public String getMeterNumber() {
		return meterNumber;
	}

	public Double getLatestReading() {
		return latestReading;
	}

	public Double getCurrentBill() {
		return currentBill;
	}

	public String getBillStatus() {
		return billStatus;
	}

	public Double getTotalConsumption() {
		return totalConsumption;
	}

	public Long getTotalPayments() {
		return totalPayments;
	}

	public List<MonthlyConsumptionResponse> getMonthlyConsumption() {
		return monthlyConsumption;
	}

	public void setMonthlyConsumption(List<MonthlyConsumptionResponse> monthlyConsumption) {
		this.monthlyConsumption = monthlyConsumption;
	}

	public List<MonthlyBillResponse> getMonthlyBills() {
		return monthlyBills;
	}

	public void setMonthlyBills(List<MonthlyBillResponse> monthlyBills) {
		this.monthlyBills = monthlyBills;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setMeterNumber(String meterNumber) {
		this.meterNumber = meterNumber;
	}

	public void setLatestReading(Double latestReading) {
		this.latestReading = latestReading;
	}

	public void setCurrentBill(Double currentBill) {
		this.currentBill = currentBill;
	}

	public void setBillStatus(String billStatus) {
		this.billStatus = billStatus;
	}

	public void setTotalConsumption(Double totalConsumption) {
		this.totalConsumption = totalConsumption;
	}

	public void setTotalPayments(Long totalPayments) {
		this.totalPayments = totalPayments;
	}
}
