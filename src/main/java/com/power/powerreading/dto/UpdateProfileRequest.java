package com.power.powerreading.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateProfileRequest {
	@NotBlank(message = "Full Name is required")
	private String fullName;

	@NotBlank(message = "Phone is required")
	private String phone;

	@NotBlank(message = "Address is required")
	private String address;

	public UpdateProfileRequest() {
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
}
