package com.example.hotbyte.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotbyte.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
	
	Optional<Payment> findByOrderId(Long orderId);
	
}