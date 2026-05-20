package com.example.hotbyte.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotbyte.entity.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

}