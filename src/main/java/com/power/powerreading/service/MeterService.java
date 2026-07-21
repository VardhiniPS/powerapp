package com.power.powerreading.service;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.MeterRequest;

public interface MeterService {
	 ApiResponse assignMeter(Long userId,MeterRequest request);
	 ApiResponse getMyMeters(String email);
	 ApiResponse getMeterById(Long id, String string);
}
