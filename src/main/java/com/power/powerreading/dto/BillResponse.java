package com.power.powerreading.dto;

import com.power.powerreading.entity.Bill;

public class BillResponse {
	private Long billId;

	private String month;

	private Double amount;

	private String status;

	public BillResponse(Bill bill) {

		this.billId = bill.getBillId();

		this.month = bill.getBillingMonth();

		this.amount = bill.getAmount();

		this.status = bill.getStatus().name();

	}

	public Long getBillId() {
		return billId;
	}

	public String getMonth() {
		return month;
	}

	public Double getAmount() {
		return amount;
	}

	public String getStatus() {
		return status;
	}
}
