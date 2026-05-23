package com.infotech.powerapp.service;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

import jakarta.servlet.http.HttpServletResponse;

public class PdfService {
	public void export(HttpServletResponse response) throws Exception {
		Document document = new Document();
		PdfWriter.getInstance(document, response.getOutputStream());
		document.open();
		document.add(new Paragraph("Power Bill Report"));
		document.close();
	}
}
