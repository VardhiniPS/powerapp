package com.infotech.powerapp.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "meter_readings")
public class MeterReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate readingDate;

    private Double startReading;

    private Double endReading;

    private Double totalUnits;

    private String imagePath;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Getter Setter

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getReadingDate() {
        return readingDate;
    }

    public void setReadingDate(LocalDate readingDate) {
        this.readingDate = readingDate;
    }

    public Double getStartReading() {
        return startReading;
    }

    public void setStartReading(Double startReading) {
        this.startReading = startReading;
    }

    public Double getEndReading() {
        return endReading;
    }

    public void setEndReading(Double endReading) {
        this.endReading = endReading;
    }

    public Double getTotalUnits() {
        return totalUnits;
    }

    public void setTotalUnits(Double totalUnits) {
        this.totalUnits = totalUnits;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}