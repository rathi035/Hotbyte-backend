package com.example.hotbyte.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotbyte.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
	
	
}