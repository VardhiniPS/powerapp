package com.power.powerreading.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.UserResponse;
import com.power.powerreading.entity.Role;
import com.power.powerreading.entity.User;

import com.power.powerreading.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

	@Mock
	private UserRepository userRepository;

	@InjectMocks
	private UserServiceImpl userService;

	private User user;

	@BeforeEach
	void setUp() {

		user = new User();

		user.setUserId(1L);

		user.setFullName("Sai Vardhini P");

		user.setEmail("sai@gmail.com");

		user.setPhone("9876543210");

		user.setAddress("Ottawa Ontario");

		user.setRole(Role.USER);

	}

	@Test
	void getUserProfile_success() {

		// Arrange

		when(userRepository.findByEmail("sai@gmail.com")).thenReturn(Optional.of(user));

		// Act

		ApiResponse response = userService.getUserProfile("sai@gmail.com");

		// Assert

		assertTrue(response.isSuccess());

		assertEquals("Profile fetched successfully", response.getMessage());

		UserResponse result = (UserResponse) response.getData();

		assertEquals("Sai Vardhini P", result.getFullName());

		assertEquals("sai@gmail.com", result.getEmail());

	}

	@Test
	void getUserProfile_userNotFound() {

		// Arrange

		when(userRepository.findByEmail("test@gmail.com")).thenReturn(Optional.empty());

		// Act + Assert

		Exception exception = org.junit.jupiter.api.Assertions.assertThrows(

				RuntimeException.class,

				() -> userService.getUserProfile("test@gmail.com")

		);

		assertEquals("User not found", exception.getMessage());

	}

}