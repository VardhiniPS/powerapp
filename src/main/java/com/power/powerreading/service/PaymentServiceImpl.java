package com.power.powerreading.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.PaymentRequest;
import com.power.powerreading.dto.PaymentResponse;
import com.power.powerreading.entity.Bill;
import com.power.powerreading.entity.BillStatus;
import com.power.powerreading.entity.NotificationType;
import com.power.powerreading.entity.Payment;
import com.power.powerreading.entity.PaymentStatus;
import com.power.powerreading.entity.User;
import com.power.powerreading.repository.BillRepository;
import com.power.powerreading.repository.PaymentRepository;
import com.power.powerreading.repository.UserRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentServiceImpl implements PaymentService {
	private final PaymentRepository paymentRepository;
	
	@Autowired
    private final BillRepository billRepository;
	
    private final UserRepository userRepository;
    
    private final NotificationService notificationService;

    public PaymentServiceImpl(
            PaymentRepository paymentRepository,
            BillRepository billRepository,
            UserRepository userRepository,NotificationService notificationService) {

        this.paymentRepository = paymentRepository;
        this.billRepository = billRepository;
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }

    @Override
    @Transactional
    public ApiResponse payBill(String email,Long billId,PaymentRequest request) {
    	
    	System.out.println("Inside PaymentService.payBill()");
    	
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Bill bill = billRepository.findById(billId)
                .orElseThrow(() -> new RuntimeException("Bill not found"));
        
		if (!bill.getUser().getUserId().equals(user.getUserId())) {
			throw new RuntimeException("Access denied");
		}

        if (bill.getStatus() == BillStatus.PAID) {
            throw new RuntimeException("Bill already paid");
        }

        Payment payment = new Payment();

        payment.setAmount(bill.getAmount());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setStatus(PaymentStatus.SUCCESS);
        payment.setBill(bill);
        payment.setUser(user);
        payment.setTransactionId("TXN" + System.currentTimeMillis());
        
        Payment saved = paymentRepository.save(payment);

        bill.setStatus(BillStatus.PAID);
        billRepository.save(bill);
        
        notificationService.sendNotification(user,"Payment successful for bill amount "
                + payment.getAmount(),NotificationType.PAYMENT_SUCCESS);
        
        return new ApiResponse(true,"Payment successful",new PaymentResponse(saved));
    }

    @Override
    public ApiResponse getPaymentHistory(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<PaymentResponse> history = paymentRepository.findByUser(user)
                .stream()
                .map(PaymentResponse::new)
                .toList();

        return new ApiResponse(true,"Payment history fetched successfully",history);
    }

	@Override
	public ApiResponse getPaymentById(String email, Long paymentId) {

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		Payment payment = paymentRepository.findById(paymentId)
				.orElseThrow(() -> new RuntimeException("Payment not found"));

		if (!payment.getUser().getUserId().equals(user.getUserId())) {

			throw new RuntimeException("Access denied");
		}

		return new ApiResponse(true,"Payment fetched successfully",new PaymentResponse(payment));
	}

}
