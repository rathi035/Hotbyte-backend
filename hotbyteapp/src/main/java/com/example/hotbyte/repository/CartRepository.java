package com.example.hotbyte.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotbyte.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {
	
	Optional<Cart> findByUserId(Long userId);

}