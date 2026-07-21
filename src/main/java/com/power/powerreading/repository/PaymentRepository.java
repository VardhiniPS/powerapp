package com.power.powerreading.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.power.powerreading.entity.Payment;
import com.power.powerreading.entity.User;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByUser(User user);
    
    long countByUser(User user);
    
    //List<Payment> findAll();
}