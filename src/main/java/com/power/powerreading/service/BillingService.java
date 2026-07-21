package com.power.powerreading.service;

import com.power.powerreading.dto.ApiResponse;

public interface BillingService {
	ApiResponse generateBill(Long readingId);

    ApiResponse getMyBills(String email);
    
    ApiResponse getAllBills();

    ApiResponse getBillsByStatus(String status);

    ApiResponse getBillingReport();
    
    ApiResponse getBillById(Long billId,String email);

    byte[] downloadBill(Long billId,String email);
}
