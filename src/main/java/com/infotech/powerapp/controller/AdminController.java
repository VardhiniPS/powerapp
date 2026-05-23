package com.infotech.powerapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.infotech.powerapp.repository.MeterReadingRepository;
import com.infotech.powerapp.repository.UserRepository;

@Controller
@RequestMapping("/admin")
public class AdminController {
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private MeterReadingRepository meterReadingRepository;

	@GetMapping("/dashboard")
	public String adminDashboard(Model model) {
		model.addAttribute("users", userRepository.findAll());
		model.addAttribute("readings", meterReadingRepository.findAll());
		return "admin-dashboard";
	}

}
