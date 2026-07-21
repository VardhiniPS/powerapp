package com.power.powerreading.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.power.powerreading.entity.Notification;
import com.power.powerreading.entity.User;

public interface NotificationRepository extends JpaRepository<Notification,Long>{
    
	List<Notification> findByUserOrderByCreatedDateDesc(User user);
	
	long countByUserAndReadStatus(User user, boolean readStatus);

}
