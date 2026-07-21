package com.power.powerreading.service;

import com.power.powerreading.entity.Bill;

public interface InvoiceService {

	byte[] generateInvoice(Bill bill);

}