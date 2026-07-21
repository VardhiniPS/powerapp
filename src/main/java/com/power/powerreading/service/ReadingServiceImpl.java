package com.power.powerreading.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.ReadingRequest;
import com.power.powerreading.dto.ReadingResponse;
import com.power.powerreading.dto.ReadingUploadResponse;
import com.power.powerreading.entity.Meter;
import com.power.powerreading.entity.Reading;
import com.power.powerreading.entity.User;
import com.power.powerreading.repository.MeterRepository;
import com.power.powerreading.repository.ReadingRepository;
import com.power.powerreading.repository.UserRepository;

@Service
public class ReadingServiceImpl implements ReadingService {
	private final ReadingRepository readingRepository;

	private final UserRepository userRepository;

	private final MeterRepository meterRepository;
	
	private final OCRService ocrService;
	
	private final BillingService billingService;

	public ReadingServiceImpl(ReadingRepository readingRepository, UserRepository userRepository,
			MeterRepository meterRepository,OCRService ocrService,BillingService billingService) {
		this.readingRepository = readingRepository;
		this.userRepository = userRepository;
		this.meterRepository = meterRepository;
		this.ocrService = ocrService;
		this.billingService=billingService;
	}

	@Override
	public ApiResponse addReading(String email, ReadingRequest request) {

		Meter meter = meterRepository.findByMeterIdAndUser_Email(request.getMeterId(), email)
				.orElseThrow(() -> new RuntimeException("Meter not found"));
		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
		
		double previousReading = 0;

		//Optional<Reading> lastReading = readingRepository.findTopByMeterOrderByIdDesc(meter);
		Optional<Reading> lastReading = readingRepository.findTopByMeterOrderByReadingIdDesc(meter);

		if (lastReading.isPresent()) {
			previousReading = lastReading.get().getCurrentReading();
		}
		
		System.out.println("Previous Reading fetched from DB = " + previousReading);
		
		double units = request.getCurrentReading() - previousReading;

		if (units < 0) {
			throw new RuntimeException("Current reading cannot be less than previous reading");
		}

		double bill = calculateBill(units);

		Reading reading = new Reading();

		//reading.setPreviousReading(request.getPreviousReading());
		reading.setPreviousReading(previousReading);
		reading.setCurrentReading(request.getCurrentReading());
		reading.setUnitsConsumed(units);
		reading.setBillAmount(bill);
		reading.setMonth(request.getMonth());
		reading.setMeter(meter);
		reading.setUser(user);
		
		System.out.println("Entity previousReading before save = " + reading.getPreviousReading());

		System.out.println("Entity currentReading before save = " + reading.getCurrentReading());

		System.out.println("Entity unitsConsumed before save = " + reading.getUnitsConsumed());
		
		Reading saved = readingRepository.save(reading);
		
		billingService.generateBill(saved.getReadingId());

		return new ApiResponse(true, "Reading added successfully", new ReadingResponse(saved));
	}

	private double calculateBill(double units) {

		double amount = 0;

		if (units <= 100) {
			amount = units * 2.5;
		} else if (units <= 300) {
			amount = (100 * 2.5) + ((units - 100) * 4);
		} else {
			amount = (100 * 2.5) + (200 * 4) + ((units - 300) * 6);
		}

		return amount;
	}

	@Override
	public ApiResponse getMyReadings(String email) {

		User user = userRepository.findByEmail(email).orElseThrow();

		// List<ReadingResponse> readings =
		// readingRepository.findByUser(user).stream().map(ReadingResponse::new).toList();

		List<ReadingResponse> readings = readingRepository.findByMeterUser(user).stream().map(ReadingResponse::new)
				.toList();

		return new ApiResponse(true, "Reading history fetched", readings);

	}

	@Override
	public ApiResponse uploadReadingImage(String email, MultipartFile image, Long meterId, String month) {
		if (image.isEmpty()) {
			throw new RuntimeException("Please upload image");
		}
		Integer reading = ocrService.extractReading(image);
		ReadingRequest request = new ReadingRequest();
		request.setMeterId(meterId);
		request.setCurrentReading(reading.doubleValue());
		request.setMonth(month);
		System.out.println("Logged user = " + email);
		System.out.println("Meter ID received = " + meterId);
		return addReading(email, request);
	}
}
