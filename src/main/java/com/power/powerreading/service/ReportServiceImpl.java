package com.power.powerreading.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.MonthlyConsumptionResponse;
import com.power.powerreading.repository.BillRepository;
import com.power.powerreading.repository.ReadingRepository;

@Service
public class ReportServiceImpl implements ReportService {

	private final ReadingRepository readingRepository;

	private final BillRepository billRepository;

	public ReportServiceImpl(ReadingRepository readingRepository, BillRepository billRepository) {

		this.readingRepository = readingRepository;

		this.billRepository = billRepository;

	}

	@Override
	public ApiResponse getMonthlyConsumption() {
		return new ApiResponse(true, "Consumption report generated", List.of());
	}

	@Override
	public ApiResponse getBillingReport() {
		return new ApiResponse(true, "Billing report generated", billRepository.findAll());
	}

	@Override
	public ApiResponse getAdminRevenueReport() {
		Double revenue = billRepository.getTotalRevenue();
		return new ApiResponse(true, "Revenue report generated", revenue);
	}

}