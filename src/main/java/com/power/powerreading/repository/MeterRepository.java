package com.power.powerreading.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.power.powerreading.entity.Meter;
import com.power.powerreading.entity.Reading;
import com.power.powerreading.entity.User;

public interface MeterRepository extends JpaRepository<Meter, Long> {
	 Optional<Meter> findByMeterIdAndUser_Email(Long meterId, String email);
	 List<Meter> findByUser(User user);

	 List<Meter> findByUser_Email(String email);
	 
	 long count();
}
