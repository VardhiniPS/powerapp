package com.power.powerreading.service;

import org.springframework.web.multipart.MultipartFile;


public interface OCRService {


    Integer extractReading(MultipartFile image);


}