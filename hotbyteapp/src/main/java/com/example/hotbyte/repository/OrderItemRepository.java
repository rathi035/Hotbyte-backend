package com.example.hotbyte.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotbyte.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}