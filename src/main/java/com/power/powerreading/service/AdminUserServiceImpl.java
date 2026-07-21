package com.power.powerreading.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.power.powerreading.dto.AdminUpdateUserRequest;
import com.power.powerreading.dto.AdminUserResponse;
import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.UpdateStatusRequest;
import com.power.powerreading.entity.Role;
import com.power.powerreading.entity.Status;
import com.power.powerreading.entity.User;
import com.power.powerreading.exception.ResourceNotFoundException;
import com.power.powerreading.repository.UserRepository;

@Service
public class AdminUserServiceImpl implements AdminUserService {
	private final UserRepository userRepository;

	public AdminUserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

//	@Override
//	public ApiResponse getAllUsers() {
//		List<User> users = userRepository.findAll();
//		List<AdminUserResponse> response = users.stream().map(AdminUserResponse::new).toList();
//		
//		return new ApiResponse(true,"Users fetched successfully",response);
//	}
	@Override
	public ApiResponse getAllUsers(String search, Pageable pageable) {

		Page<User> users;

		if (search == null || search.isBlank()) {
			users = userRepository.findAll(pageable);
		} else {
			users = userRepository.findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(search, search,
					pageable);
		}
		return new ApiResponse(true, "Users fetched successfully", users.map(AdminUserResponse::new));
	}

	@Override
	public ApiResponse getUserById(Long id) {
		User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));

		return new ApiResponse(true, "User fetched successfully", new AdminUserResponse(user));

	}

	@Override
	public ApiResponse deleteUser(Long id) {

		User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
		userRepository.delete(user);

		return new ApiResponse(true, "User deleted successfully", null);
	}

	@Override
	public ApiResponse updateUser(Long id, AdminUpdateUserRequest request) {
		User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
		user.setFullName(request.getFullName());
		user.setPhone(request.getPhone());
		user.setAddress(request.getAddress());

		if (request.getRole() != null) {
			user.setRole(Role.valueOf(request.getRole()));
		}

		User updated = userRepository.save(user);

		return new ApiResponse(true,"User updated successfully",new AdminUserResponse(updated));
	}

	@Override
	public ApiResponse updateUserStatus(Long id, UpdateStatusRequest request) {
		User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));

		if (request.getStatus() == null || request.getStatus().isBlank()) {

			throw new IllegalArgumentException("Status cannot be empty");
		}

		user.setStatus(Status.valueOf(request.getStatus().toUpperCase()));

		User updatedUser = userRepository.save(user);

		return new ApiResponse(true,"User status updated successfully",new AdminUserResponse(updatedUser));
	}
}