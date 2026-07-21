package com.power.powerreading.dto;

import com.power.powerreading.entity.User;

public class AdminUserResponse {
	private Long userId;
	private String fullName;
	private String email;
	private String phone;
	private String address;
	private String role;
	private String status;

	public AdminUserResponse(User user) {
		this.userId = user.getUserId();
		this.fullName = user.getFullName();
		this.email = user.getEmail();
		this.phone = user.getPhone();
		this.address = user.getAddress();
		this.role = user.getRole().name();
		//this.status = user.getStatus().name();
		this.status=user.getStatus().toString();
	}

	public Long getUserId() {
		return userId;
	}

	public String getFullName() {
		return fullName;
	}

	public String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}

	public String getAddress() {
		return address;
	}

	public String getRole() {
		return role;
	}

	public String getStatus() {
		return status;
	}

}
