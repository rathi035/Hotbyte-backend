package com.example.hotbyte.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotbyte.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
	
	
}