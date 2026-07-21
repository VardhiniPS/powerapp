package com.power.powerreading.service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;

@Service
public class OCRServiceImpl implements OCRService {

	private final ImageProcessingService imageProcessingService;

	public OCRServiceImpl(ImageProcessingService imageProcessingService) {
		this.imageProcessingService = imageProcessingService;
	}

	@Override
	public Integer extractReading(MultipartFile image) {

		try {

			File tempFile = File.createTempFile("meter",
					image.getOriginalFilename().substring(image.getOriginalFilename().lastIndexOf(".")));

			image.transferTo(tempFile);

			ITesseract tesseract = new Tesseract();

			tesseract.setDatapath("C:\\Program Files\\Tesseract-OCR\\tessdata");

			// OCR Mode
			tesseract.setPageSegMode(6);

			// Allow only digits
			tesseract.setTessVariable("tessedit_char_whitelist", "0123456789");

			// OCR on original image
			System.out.println("Original image path = " + tempFile.getAbsolutePath());

			String originalOCR = tesseract.doOCR(tempFile);

			System.out.println("ORIGINAL OCR = ");
			System.out.println(originalOCR);

			// OCR on processed image
			File processedFile = imageProcessingService.preprocess(tempFile);

			System.out.println("Processed image path = " + processedFile.getAbsolutePath());

			String result = tesseract.doOCR(processedFile);

			System.out.println("PROCESSED OCR = ");
			System.out.println(result);

			System.out.println("RAW OCR = ");
			System.out.println(result);

			// Keep original OCR output
			String rawText = result;

			// Find numbers having 3 to 6 digits
			//Pattern pattern = Pattern.compile("\\b\\d{3,6}\\b");
			Pattern pattern = Pattern.compile("\\d+");

			Matcher matcher = pattern.matcher(rawText);

			List<String> numbers = new ArrayList<>();

//			while (matcher.find()) {
//				numbers.add(matcher.group());
//			}
			
			while (matcher.find()) {
				String number = matcher.group();
				if (number.length() >= 3 && number.length() <= 6) {
					numbers.add(number);
				}
			}

			System.out.println("Detected numbers = " + numbers);

			Integer reading = null;

			for (String number : numbers) {

				// Ignore years
				if (number.equals("2023") || number.equals("2024") || number.equals("2025") || number.equals("2026")) {

					continue;

				}

				reading = Integer.parseInt(number);

				break;

			}

			if (reading == null) {

				throw new RuntimeException("Meter reading not detected");

			}

			System.out.println("FINAL READING = " + reading);

			/*
			 * tempFile.delete();
			 * 
			 * if (processedFile.exists()) { processedFile.delete(); }
			 */

			return reading;

		} catch (Exception e) {

			throw new RuntimeException("OCR failed : " + e.getMessage());

		}

	}

}