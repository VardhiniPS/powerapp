package com.power.powerreading.dto;

public class ReadingUploadResponse {

	private Double extractedReading;

	private String imageName;

	public ReadingUploadResponse() {
	}

	public ReadingUploadResponse(Double extractedReading, String imageName) {
		this.extractedReading = extractedReading;
		this.imageName = imageName;
	}

	public Double getExtractedReading() {
		return extractedReading;
	}

	public void setExtractedReading(Double extractedReading) {
		this.extractedReading = extractedReading;
	}

	public String getImageName() {
		return imageName;
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}
}