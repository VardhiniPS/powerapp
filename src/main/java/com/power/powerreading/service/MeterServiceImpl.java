package com.power.powerreading.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.MeterRequest;
import com.power.powerreading.dto.MeterResponse;
import com.power.powerreading.entity.Meter;
import com.power.powerreading.entity.User;
import com.power.powerreading.repository.MeterRepository;
import com.power.powerreading.repository.UserRepository;

@Service
public class MeterServiceImpl implements MeterService {
	private final MeterRepository meterRepository;

	private final UserRepository userRepository;

	public MeterServiceImpl(MeterRepository meterRepository, UserRepository userRepository) {
		this.meterRepository = meterRepository;
		this.userRepository = userRepository;
	}

	@Override
	public ApiResponse assignMeter(Long userId, MeterRequest request) {
		User user = userRepository.findById(userId).orElseThrow();
		Meter meter = new Meter();
		meter.setMeterNumber(request.getMeterNumber());
		meter.setMeterType(request.getMeterType());
		meter.setUser(user);
		Meter saved = meterRepository.save(meter);
		return new ApiResponse(true, "Meter assigned successfully", new MeterResponse(saved));
	}

	@Override
	public ApiResponse getMyMeters(String email) {

		List<MeterResponse> meters = meterRepository.findByUser_Email(email).stream().map(MeterResponse::new).toList();
		return new ApiResponse(true, "Meters fetched successfully", meters);
	}

	@Override
	public ApiResponse getMeterById(Long id, String email) {

		Meter meter = meterRepository.findByMeterIdAndUser_Email(id, email)
				.orElseThrow(() -> new RuntimeException("Meter not found"));

		return new ApiResponse(true, "Meter fetched successfully", new MeterResponse(meter));

	}
}