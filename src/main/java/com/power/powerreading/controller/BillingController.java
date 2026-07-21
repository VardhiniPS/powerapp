package com.power.powerreading.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.entity.Bill;
import com.power.powerreading.repository.BillRepository;
import com.power.powerreading.service.BillingService;
import com.power.powerreading.service.InvoiceService;

@RestController
@RequestMapping("/api/bills")
public class BillingController {

	private final BillingService billingService;
	
	@Autowired
	private InvoiceService invoiceService;

	@Autowired
	private BillRepository billRepository;


	public BillingController(BillingService billingService,InvoiceService invoiceService,BillRepository billRepository) {
		this.billingService = billingService;
		this.invoiceService = invoiceService;
		this.billRepository = billRepository;
	}

	@GetMapping("/my")
	public ResponseEntity<ApiResponse> getMyBills(Authentication authentication) {
		return ResponseEntity.ok(billingService.getMyBills(authentication.getName()));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse> getBillById(@PathVariable Long id, Authentication authentication) {

		ApiResponse response = billingService.getBillById(id, authentication.getName());

		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{id}/download")
	public ResponseEntity<byte[]> downloadBill(@PathVariable Long id, Authentication authentication) {

		byte[] pdf = billingService.downloadBill(id, authentication.getName());

		return ResponseEntity.ok().header("Content-Disposition", "attachment; filename=bill.pdf")
				.header("Content-Type", "application/pdf").body(pdf);

	}

//	@GetMapping("/{id}/invoice")
//	public ResponseEntity<byte[]> downloadInvoice(@PathVariable Long id) {
//
//		Bill bill = billRepository.findById(id).orElseThrow(() -> new RuntimeException("Bill not found"));
//
//		byte[] pdf = invoiceService.generateInvoice(bill);
//
//		return ResponseEntity.ok().header("Content-Disposition", "attachment; filename=invoice.pdf")
//				.header("Content-Type", "application/pdf").body(pdf);
//
//	}
	
	@GetMapping("/{id}/invoice")
	public ResponseEntity<byte[]> downloadInvoice(@PathVariable Long id, Authentication authentication) {

		Bill bill = billRepository.findById(id).orElseThrow(() -> new RuntimeException("Bill not found"));

		byte[] pdf = invoiceService.generateInvoice(bill);

		return ResponseEntity.ok().header("Content-Disposition", "attachment; filename=invoice.pdf")
				.header("Content-Type", "application/pdf").body(pdf);

	}
	
}
