package com.power.powerreading.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.power.powerreading.entity.Role;
import com.power.powerreading.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
 
    // Get all users by role
    List<User> findByRole(Role role);

    // Get active users
    List<User> findByStatus(Boolean status);
	Page<User> findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String fullName, String email,
			Pageable pageable);
}
