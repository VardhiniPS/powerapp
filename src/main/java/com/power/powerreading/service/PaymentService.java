package com.power.powerreading.service;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.PaymentRequest;

public interface PaymentService {
	ApiResponse payBill(String email,Long billId,PaymentRequest request);

    ApiResponse getPaymentHistory(String email);
    
    ApiResponse getPaymentById(String email,Long paymentId);

	//ApiResponse payBill(Long billId);
}
