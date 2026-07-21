package com.power.powerreading.service;

import org.springframework.web.multipart.MultipartFile;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.ReadingRequest;

public interface ReadingService {
	ApiResponse addReading(String email,ReadingRequest request);

    ApiResponse getMyReadings(String email);
    
    ApiResponse uploadReadingImage(String email,MultipartFile image,Long meterId,String month);
}
