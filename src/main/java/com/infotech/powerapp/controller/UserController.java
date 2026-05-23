package com.infotech.powerapp.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.infotech.powerapp.entity.MeterReading;
import com.infotech.powerapp.repository.MeterReadingRepository;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

@Controller
@RequestMapping("/user")
public class UserController {
	@Autowired
	private MeterReadingRepository repository;

	@GetMapping("/add-reading")
	public String addReadingPage() {
		return "add-reading";
	}

	@PostMapping("/save-reading")
	public String saveReading(@RequestParam Double startReading, @RequestParam Double endReading,
			@RequestParam MultipartFile image) throws IOException {
		String uploadDir = System.getProperty("user.dir") + "/uploads/";
		File dir = new File(uploadDir);
		if (!dir.exists()) {
			dir.mkdirs();
		}
		String fileName = image.getOriginalFilename();
		image.transferTo(new File(uploadDir + fileName));
		MeterReading reading = new MeterReading();
		reading.setReadingDate(LocalDate.now());
		reading.setStartReading(startReading);
		reading.setEndReading(endReading);
		reading.setTotalUnits(endReading - startReading);
		reading.setImagePath(fileName);
		repository.save(reading);
		return "redirect:/user/readings";
	}
	@GetMapping("/readings")
	public String readings(Model model) {
		model.addAttribute("list", repository.findAll());
		return "readings";
	}


}
