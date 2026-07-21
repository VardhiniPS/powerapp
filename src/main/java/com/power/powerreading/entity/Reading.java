package com.power.powerreading.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "readings")
public class Reading {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long readingId;

	private Double previousReading;
	private Double currentReading;
	private Double unitsConsumed;
	private Double billAmount;
	private String month;
	private LocalDateTime createdDate;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	private User user;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="meter_id")
	private Meter meter;
	
	@OneToOne(mappedBy="reading")
	private Bill bill;
	
	public Reading() {
	}

	@PrePersist
	public void onCreate() {
		createdDate = LocalDateTime.now();
	}

	public Long getReadingId() {
		return readingId;
	}

	public Double getPreviousReading() {
		return previousReading;
	}

	public void setPreviousReading(Double previousReading) {
		this.previousReading = previousReading;
	}

	public Double getCurrentReading() {
		return currentReading;
	}

	public void setCurrentReading(Double currentReading) {
		this.currentReading = currentReading;
	}

	public Double getUnitsConsumed() {
		return unitsConsumed;
	}

	public void setUnitsConsumed(Double unitsConsumed) {
		this.unitsConsumed = unitsConsumed;
	}

	public Double getBillAmount() {
		return billAmount;
	}

	public void setBillAmount(Double billAmount) {
		this.billAmount = billAmount;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	public Meter getMeter() {
	    return meter;
	}

	public void setMeter(Meter meter) {
	    this.meter = meter;
	}
	
	public Bill getBill(){
	    return bill;
	}
	
	public void setBill(Bill bill) {
		this.bill=bill;
	}
}
