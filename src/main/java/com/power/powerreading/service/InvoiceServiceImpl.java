package com.power.powerreading.service;

import java.io.ByteArrayOutputStream;

import org.springframework.stereotype.Service;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import com.power.powerreading.entity.Bill;
import com.power.powerreading.service.InvoiceService;

@Service
public class InvoiceServiceImpl implements InvoiceService {

	@Override
	public byte[] generateInvoice(Bill bill) {

		try {

			ByteArrayOutputStream output = new ByteArrayOutputStream();

			Document document = new Document();

			PdfWriter.getInstance(document, output);

			document.open();

			document.add(new Paragraph("POWER READING SYSTEM"));

			document.add(new Paragraph("Electricity Invoice"));

			document.add(new Paragraph("----------------------"));

			document.add(new Paragraph("Month : " + bill.getBillingMonth()));

			document.add(new Paragraph("Amount : $" + bill.getAmount()));

			document.add(new Paragraph("Status : " + bill.getStatus()));

			document.close();

			return output.toByteArray();

		} catch (Exception e) {

			throw new RuntimeException("PDF generation failed");

		}

	}

}