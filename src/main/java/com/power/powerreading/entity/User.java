package com.power.powerreading.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "users")
public class User {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @NotBlank(message = "Full name is required")
    @Column(nullable = false)
    private String fullName;

    @Email(message = "Invalid email")
    @NotBlank(message = "Email is required")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must contain at least 6 characters")
    @Column(nullable = false)
    private String password;

    @NotBlank(message = "Phone number is required")
    @Column(nullable = false)
    private String phone;

    @Column(length = 500)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

//    @Column(nullable = false)
//    private Boolean status = true;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.ACTIVE;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @OneToMany(mappedBy="user",cascade=CascadeType.ALL)
    private List<Bill> bills;
    
    @OneToMany(mappedBy="user",cascade=CascadeType.ALL)
    private List<Notification> notifications;
    
    public User() {
    }
    
    @PrePersist
    public void onCreate() {
        this.createdDate = LocalDateTime.now();
    }

    public Long getUserId() {
        return userId;
    }

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	private List<Reading> readings = new ArrayList<>();
    
	@OneToMany(mappedBy="user",cascade=CascadeType.ALL)
	private List<Meter> meters;
	
	 @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	 private List<Payment> payments;
	
    public List<Bill> getBills() {
		return bills;
	}

	 public void setBills(List<Bill> bills) {
		 this.bills = bills;
	 }

	 public List<Reading> getReadings() {
		 return readings;
	 }

	 public void setReadings(List<Reading> readings) {
		 this.readings = readings;
	 }

	 public List<Meter> getMeters() {
		 return meters;
	 }

	 public void setMeters(List<Meter> meters) {
		 this.meters = meters;
	 }

	 public List<Payment> getPayments() {
		 return payments;
	 }

	 public void setPayments(List<Payment> payments) {
		 this.payments = payments;
	 }

	public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status2) {
        this.status = status2;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

	public List<Notification> getNotifications() {
		return notifications;
	}

	public void setNotifications(List<Notification> notifications) {
		this.notifications = notifications;
	}
}
