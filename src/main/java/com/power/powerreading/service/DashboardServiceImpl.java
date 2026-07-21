package com.power.powerreading.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.power.powerreading.dto.AdminDashboardResponse;
import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.MonthlyBillResponse;
import com.power.powerreading.dto.MonthlyConsumptionResponse;
import com.power.powerreading.dto.UserDashboardResponse;
import com.power.powerreading.entity.Bill;
import com.power.powerreading.entity.BillStatus;
import com.power.powerreading.entity.Meter;
import com.power.powerreading.entity.Reading;
import com.power.powerreading.entity.User;
import com.power.powerreading.exception.ResourceNotFoundException;
import com.power.powerreading.repository.BillRepository;
import com.power.powerreading.repository.MeterRepository;
import com.power.powerreading.repository.PaymentRepository;
import com.power.powerreading.repository.ReadingRepository;
import com.power.powerreading.repository.UserRepository;

@Service
public class DashboardServiceImpl implements DashboardService {
	private final UserRepository userRepository;

	private final MeterRepository meterRepository;

	private final ReadingRepository readingRepository;

	private final BillRepository billRepository;

	private final PaymentRepository paymentRepository;

	public DashboardServiceImpl(UserRepository userRepository,MeterRepository meterRepository,
			ReadingRepository readingRepository,BillRepository billRepository,PaymentRepository paymentRepository) {

		this.userRepository = userRepository;

		this.meterRepository = meterRepository;

		this.readingRepository = readingRepository;

		this.billRepository = billRepository;

		this.paymentRepository = paymentRepository;

	}

	@Override
	public ApiResponse getUserDashboard(String email) {

		User user = userRepository.findByEmail(email).orElseThrow(() ->
        new ResourceNotFoundException("User not found"));

		Meter meter = meterRepository.findByUser(user).stream().findFirst().orElse(null);

		Double latestReading = null;

		Double currentBill = null;

		String billStatus = null;

		if (meter != null) {
			//Reading reading = meter.getReadings().stream().findFirst().orElse(null);
			
			Reading reading = meter.getReadings()
			        .stream()
			        .max(
			            Comparator.comparing(
			                Reading::getCreatedDate
			            )
			        )
			        .orElse(null);
			
			if (reading != null) {
				latestReading = reading.getCurrentReading();
				if (reading.getBill() != null) {
					currentBill = reading.getBill().getAmount();
					billStatus = reading.getBill().getStatus().name();
				}
			}
		}

		Double totalConsumption = meter == null ? 0 : meter.getReadings().stream().mapToDouble(Reading::getUnitsConsumed).sum();
		
		//Long payments = paymentRepository.findByUser(user).stream().count();
		
		List<MonthlyConsumptionResponse> consumptionList = new ArrayList<>();

		List<MonthlyBillResponse> billList = new ArrayList<>();

		if (meter != null) {

			for (Reading r : meter.getReadings()) {

				String month = r.getCreatedDate().getMonth().name();

				consumptionList.add(

						new MonthlyConsumptionResponse(month, r.getUnitsConsumed())

				);

				if (r.getBill() != null) {

					billList.add(

							new MonthlyBillResponse(month, r.getBill().getAmount())

					);

				}

			}

		}
		
		long payments = paymentRepository.countByUser(user);

		UserDashboardResponse response = new UserDashboardResponse(
				user.getFullName(),
				user.getEmail(),
				meter != null ? meter.getMeterNumber() : null,
				latestReading,
				currentBill,
				billStatus,
				totalConsumption,
				payments,
				consumptionList,
				billList
				);

		return new ApiResponse(true,"User dashboard loaded",response);

	}

	@Override
	public ApiResponse getAdminDashboard() {

		long users = userRepository.count();

		long meters = meterRepository.count();

		long readings = readingRepository.count();

		long bills = billRepository.count();

		long paid = billRepository.countByStatus(BillStatus.PAID);

		long pending = billRepository.countByStatus(BillStatus.PENDING);

		//double revenue = billRepository.findByStatus(BillStatus.PAID).stream().mapToDouble(Bill::getAmount).sum();
		
		double revenue = billRepository.getTotalRevenue();

		AdminDashboardResponse response = new AdminDashboardResponse(users,meters,readings,bills,paid,pending,revenue);

		return new ApiResponse(true,"Admin dashboard loaded",response);

	}
}
