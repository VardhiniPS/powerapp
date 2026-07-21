package com.power.powerreading.service;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.power.powerreading.dto.AdminBillResponse;
import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.BillResponse;
import com.power.powerreading.dto.BillingReportResponse;
import com.power.powerreading.entity.Bill;
import com.power.powerreading.entity.BillStatus;
import com.power.powerreading.entity.NotificationType;
import com.power.powerreading.entity.Reading;
import com.power.powerreading.entity.User;
import com.power.powerreading.repository.BillRepository;
import com.power.powerreading.repository.ReadingRepository;
import com.power.powerreading.repository.UserRepository;

@Service
public class BillingServiceImpl implements BillingService {
	private final BillRepository billRepository;

	private final ReadingRepository readingRepository;

	private final UserRepository userRepository;
	
	private final NotificationService notificationService;

	public BillingServiceImpl(BillRepository billRepository, ReadingRepository readingRepository,
			UserRepository userRepository,NotificationService notificationService) {

		this.billRepository = billRepository;

		this.readingRepository = readingRepository;

		this.userRepository = userRepository;
		
		this.notificationService = notificationService;

	}

	@Override
	public ApiResponse generateBill(Long readingId) {
		
		Optional<Bill> existingBill = billRepository.findByReadingReadingId(readingId);

		if(existingBill.isPresent()) {
		    return new ApiResponse(false,"Bill already generated for this reading",null);
		}
		
		Reading reading = readingRepository.findById(readingId)
				.orElseThrow(() -> new RuntimeException("Reading not found"));

		System.out.println("Reading ID = " + reading.getReadingId());
		System.out.println("Meter = " + reading.getMeter());

		if (reading.getMeter() == null) {
			throw new RuntimeException("Meter is NULL");
		}

		System.out.println("Meter ID = " + reading.getMeter().getMeterId());
		System.out.println("User = " + reading.getMeter().getUser());

		Bill bill = new Bill();

		bill.setAmount(reading.getBillAmount());
		bill.setBillingMonth(reading.getMonth());
		bill.setDueDate(LocalDateTime.now().plusDays(30));
		bill.setReading(reading);
		bill.setUser(reading.getMeter().getUser());
		bill.setBillNumber("BILL" + System.currentTimeMillis());

		Bill saved = billRepository.save(bill);
		
		notificationService.sendNotification(saved.getUser(),"Your electricity bill for "
		        + saved.getBillingMonth()
		        + " has been generated. Amount: "
		        + saved.getAmount(),
		        NotificationType.BILL_GENERATED);

		return new ApiResponse(true, "Bill generated successfully", new BillResponse(saved));
	}

	@Override
	public ApiResponse getMyBills(String email) {

		User user = userRepository.findByEmail(email).orElseThrow();

		List<BillResponse> bills = billRepository.findByUser(user).stream().map(BillResponse::new).toList();

		return new ApiResponse(true, "Bills fetched successfully", bills);

	}
	
	@Override
	public ApiResponse getBillById(Long billId, String email) {

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		Bill bill = billRepository.findById(billId).orElseThrow(() -> new RuntimeException("Bill not found"));

		if (!bill.getUser().getUserId().equals(user.getUserId())) {

			return new ApiResponse(false, "Access denied", null);

		}

		return new ApiResponse(true, "Bill fetched successfully", new BillResponse(bill));

	}
	
	@Override
	public ApiResponse getAllBills(){


	    List<AdminBillResponse> bills =billRepository.findAll()
	    		.stream()
	    		.map(AdminBillResponse::new).toList();

	    return new ApiResponse(true,"All bills fetched successfully",bills);

	}
	
	@Override
	public ApiResponse getBillsByStatus(String status){

	    BillStatus billStatus =BillStatus.valueOf(status.toUpperCase());

	    List<AdminBillResponse> bills =billRepository
	    		.findByStatus(billStatus).stream()
	    		.map(AdminBillResponse::new).toList();

	    return new ApiResponse(true,"Bills fetched successfully",bills);

	}

	@Override
	public ApiResponse getBillingReport(){
		long total = billRepository.count();
	    long paid = billRepository.countByStatus(BillStatus.PAID);
	    long pending = billRepository.countByStatus(BillStatus.PENDING);
	    double revenue = billRepository.findByStatus(BillStatus.PAID).stream()
	    		.mapToDouble(Bill::getAmount).sum();
	    
	    BillingReportResponse report = new BillingReportResponse(total,paid,pending,revenue);

	    return new ApiResponse(true,"Billing report generated",report);

	}

	@Override
	public byte[] downloadBill(Long billId, String email) {

		User user = userRepository.findByEmail(email).orElseThrow();

		Bill bill = billRepository.findById(billId).orElseThrow();

		if (!bill.getUser().getUserId().equals(user.getUserId())) {

			throw new RuntimeException("Access denied");

		}

		String invoice =

				"POWER READING SYSTEM\n\n"

						+ "Bill Number : " + bill.getBillNumber() + "\n"

						+ "Month : " + bill.getBillingMonth() + "\n"

						+ "Amount : " + bill.getAmount() + "\n"

						+ "Due Date : " + bill.getDueDate() + "\n"

						+ "Status : " + bill.getStatus();

		return invoice.getBytes(StandardCharsets.UTF_8);

	}
}
