package com.power.powerreading.dto;

public class BillingReportResponse {
	private long totalBills;

	private long paidBills;

	private long pendingBills;

	private double totalRevenue;

	public BillingReportResponse(long totalBills, long paidBills, long pendingBills, double totalRevenue) {

		this.totalBills = totalBills;

		this.paidBills = paidBills;

		this.pendingBills = pendingBills;

		this.totalRevenue = totalRevenue;

	}

	public long getTotalBills() {
		return totalBills;
	}

	public long getPaidBills() {
		return paidBills;
	}

	public long getPendingBills() {
		return pendingBills;
	}

	public double getTotalRevenue() {
		return totalRevenue;
	}
}
