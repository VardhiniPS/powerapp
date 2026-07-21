package com.power.powerreading.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.power.powerreading.entity.Meter;
import com.power.powerreading.entity.Reading;
import com.power.powerreading.entity.User;

public interface ReadingRepository extends JpaRepository<Reading, Long> {
	//List<Reading> findByUser(User user);
	List<Reading> findByMeterUser(User user);
	List<Reading> findByMeter(Meter meter);
	
	//Optional<Reading> findTopByMeterOrderByIdDesc(Meter meter);
	Optional<Reading> findTopByMeterOrderByReadingIdDesc(Meter meter);
}
