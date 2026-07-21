package com.power.powerreading.dto;

import jakarta.validation.constraints.NotBlank;

public class AdminUpdateUserRequest {
	@NotBlank(message = "Full name required")
	private String fullName;

	@NotBlank(message = "Phone required")
	private String phone;

	private String address;

	private String role;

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

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
}
