package com.power.powerreading.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.power.powerreading.entity.Bill;
import com.power.powerreading.entity.BillStatus;
import com.power.powerreading.entity.User;

public interface BillRepository extends JpaRepository<Bill,Long>{
    List<Bill> findByUser(User user);
    List<Bill> findByStatus(BillStatus status);

    long countByStatus(BillStatus status);
    
    Optional<Bill> findByReadingReadingId(Long readingId);
    
    @Query("""
    		SELECT COALESCE(SUM(b.amount),0)
    		FROM Bill b
    		WHERE b.status = com.power.powerreading.entity.BillStatus.PAID
    		""")
    		Double getTotalRevenue();
}
