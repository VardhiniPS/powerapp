package com.power.powerreading.service;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.LoginRequest;
import com.power.powerreading.dto.RegisterRequest;
import com.power.powerreading.dto.UpdateProfileRequest;

public interface UserService {
	ApiResponse registerUser(RegisterRequest request);

    ApiResponse loginUser(LoginRequest request);
    
    ApiResponse getUserProfile(String email);
    
    ApiResponse updateUserProfile(String email,UpdateProfileRequest request);
    
	ApiResponse getAllUsers(int page, int size, String sortBy);
}
