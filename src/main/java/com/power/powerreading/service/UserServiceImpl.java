package com.power.powerreading.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.LoginRequest;
import com.power.powerreading.dto.LoginResponse;
import com.power.powerreading.dto.RegisterRequest;
import com.power.powerreading.dto.UpdateProfileRequest;
import com.power.powerreading.dto.UserResponse;
import com.power.powerreading.entity.Role;
import com.power.powerreading.entity.Status;
import com.power.powerreading.entity.User;
import com.power.powerreading.exception.DuplicateResourceException;
import com.power.powerreading.exception.ResourceNotFoundException;
import com.power.powerreading.exception.UnauthorizedException;
import com.power.powerreading.jwt.JwtUtil;
import com.power.powerreading.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;

	private final PasswordEncoder passwordEncoder;

	private final JwtUtil jwtUtil;

	private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

	public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {

		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;

	}

	@Override
	public ApiResponse registerUser(RegisterRequest request) {

		log.info("Registration attempt for email: {}", request.getEmail());

		if (userRepository.existsByEmail(request.getEmail())) {

			log.warn("Registration failed. Email already exists: {}", request.getEmail());

			throw new DuplicateResourceException("Email already registered");
		}

		User user = new User();

		user.setFullName(request.getFullName());

		user.setEmail(request.getEmail());

		user.setPassword(passwordEncoder.encode(request.getPassword()));

		user.setPhone(request.getPhone());

		user.setAddress(request.getAddress());

		// Default role

		user.setRole(Role.USER);

		// Default status

		user.setStatus(Status.ACTIVE);

		User savedUser = userRepository.save(user);

		log.info("User registered successfully. UserId: {}", savedUser.getUserId());

		return new ApiResponse(true, "User registered successfully", savedUser.getUserId());

	}

	@Override
	public ApiResponse loginUser(LoginRequest request) {

		log.info("Login attempt for email: {}", request.getEmail());

		User user = userRepository.findByEmail(request.getEmail()).orElse(null);

		if (user == null) {

			log.warn("Login failed. User not found: {}", request.getEmail());

			throw new UnauthorizedException("Invalid email or password");

		}

		boolean passwordMatch = passwordEncoder.matches(request.getPassword(), user.getPassword());

		if (!passwordMatch) {

			log.warn("Login failed. Invalid password for userId: {}", user.getUserId());

			throw new UnauthorizedException("Invalid email or password");

		}

		if (user.getStatus() == Status.INACTIVE) {

			log.warn("Login blocked. Inactive account userId: {}", user.getUserId());

			throw new UnauthorizedException("User account is inactive");

		}

		String token = jwtUtil.generateToken(user.getEmail());

		log.info("Login successful for userId: {}", user.getUserId());

		LoginResponse loginResponse = new LoginResponse(token, "Bearer", 86400L, new UserResponse(user));

		return new ApiResponse(true, "Login Successful", loginResponse);

	}

	@Override
	public ApiResponse getUserProfile(String email) {

		log.debug("Fetching profile for email: {}", email);

		User user = userRepository.findByEmail(email).orElseThrow(() -> {

			log.warn("Profile not found for email: {}", email);

			return new ResourceNotFoundException("User not found");

		});

		UserResponse response = new UserResponse(user);

		log.info("Profile fetched successfully for userId: {}", user.getUserId());

		return new ApiResponse(true, "Profile fetched successfully", response);

	}

	@Override
	public ApiResponse updateUserProfile(String email, UpdateProfileRequest request) {

		log.info("Updating profile for email: {}", email);

		User user = userRepository.findByEmail(email).orElseThrow(() -> {

			log.warn("Update failed. User not found: {}", email);

			return new ResourceNotFoundException("User not found");

		});

		user.setFullName(request.getFullName());

		user.setPhone(request.getPhone());

		user.setAddress(request.getAddress());

		User updatedUser = userRepository.save(user);

		log.info("Profile updated successfully for userId: {}", updatedUser.getUserId());

		UserResponse response = new UserResponse(updatedUser);

		return new ApiResponse(true, "Profile updated successfully", response);

	}

	@Override
	public ApiResponse getAllUsers(int page, int size, String sortBy) {

		log.info("Fetching users. Page: {}, Size: {}, SortBy: {}", page, size, sortBy);

		Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());

		Page<User> users = userRepository.findAll(pageable);

		log.info("Total users fetched: {}", users.getTotalElements());

		List<UserResponse> response = users.getContent().stream().map(UserResponse::new).toList();

		return new ApiResponse(true, "Users fetched successfully", response);

	}

}