package com.power.powerreading.dto;

import com.power.powerreading.entity.Bill;

public class AdminBillResponse {
	private Long billId;

	private String customerName;

	private String email;

	private Double amount;

	private String month;

	private String status;

	public AdminBillResponse(Bill bill) {

		this.billId = bill.getBillId();

		this.customerName = bill.getUser().getFullName();

		this.email = bill.getUser().getEmail();

		this.amount = bill.getAmount();

		this.month = bill.getBillingMonth();

		this.status = bill.getStatus().name();

	}

	public Long getBillId() {
		return billId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public String getEmail() {
		return email;
	}

	public Double getAmount() {
		return amount;
	}

	public String getMonth() {
		return month;
	}

	public String getStatus() {
		return status;
	}
}
