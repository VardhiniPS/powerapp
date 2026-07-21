package com.power.powerreading.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name="meters")
public class Meter {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long meterId;

	@Column(unique = true, nullable = false)
	private String meterNumber;

	private String meterType;

	@Enumerated(EnumType.STRING)
	private MeterStatus status;

	private LocalDateTime createdDate;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	private User user;

	@OneToMany(mappedBy = "meter", cascade = CascadeType.ALL)
	private List<Reading> readings;

	public Meter() {

	}

	@PrePersist
	public void onCreate() {

		createdDate = LocalDateTime.now();

		if (status == null) {
			status = MeterStatus.ACTIVE;
		}

	}

	public Long getMeterId() {
		return meterId;
	}

	public String getMeterNumber() {
		return meterNumber;
	}

	public void setMeterNumber(String meterNumber) {
		this.meterNumber = meterNumber;
	}

	public String getMeterType() {
		return meterType;
	}

	public void setMeterType(String meterType) {
		this.meterType = meterType;
	}

	public MeterStatus getStatus() {
		return status;
	}

	public void setStatus(MeterStatus status) {
		this.status = status;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public List<Reading> getReadings() {
		return readings;
	}

	public void setReadings(List<Reading> readings) {
		this.readings = readings;
	}

	public void setMeterId(Long meterId) {
		this.meterId = meterId;
	}
}
