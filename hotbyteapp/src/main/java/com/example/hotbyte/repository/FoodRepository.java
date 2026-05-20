package com.example.hotbyte.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotbyte.entity.Food;

public interface FoodRepository extends JpaRepository<Food, Long> {
	
	
}