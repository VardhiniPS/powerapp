package com.infotech.powerapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.infotech.powerapp.entity.MeterReading;

public interface MeterReadingRepository extends JpaRepository<MeterReading, Long> {

}
