package com.power.powerreading.service;

import org.springframework.data.domain.Pageable;

import com.power.powerreading.dto.AdminUpdateUserRequest;
import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.UpdateStatusRequest;

public interface AdminUserService {
	//ApiResponse getAllUsers();
    //ApiResponse getUserById(Long id);
    //ApiResponse deleteUser(Long id);
    ApiResponse getAllUsers(String search,Pageable pageable);
    ApiResponse getUserById(Long id);
    ApiResponse updateUser(Long id,AdminUpdateUserRequest request);
    ApiResponse deleteUser(Long id);
    ApiResponse updateUserStatus(Long id,UpdateStatusRequest request);
}
