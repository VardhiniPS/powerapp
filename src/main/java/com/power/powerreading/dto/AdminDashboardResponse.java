package com.power.powerreading.dto;

public class AdminDashboardResponse {
	private long totalUsers;

	private long totalMeters;

	private long totalReadings;

	private long totalBills;

	private long paidBills;

	private long pendingBills;

	private double totalRevenue;

	public AdminDashboardResponse(long totalUsers, long totalMeters, long totalReadings, long totalBills,
			long paidBills, long pendingBills, double totalRevenue) {

		this.totalUsers = totalUsers;

		this.totalMeters = totalMeters;

		this.totalReadings = totalReadings;

		this.totalBills = totalBills;

		this.paidBills = paidBills;

		this.pendingBills = pendingBills;

		this.totalRevenue = totalRevenue;

	}

	public long getTotalUsers() {
		return totalUsers;
	}

	public long getTotalMeters() {
		return totalMeters;
	}

	public long getTotalReadings() {
		return totalReadings;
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
