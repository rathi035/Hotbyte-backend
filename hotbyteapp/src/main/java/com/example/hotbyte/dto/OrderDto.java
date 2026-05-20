package com.example.hotbyte.dto;

import java.util.List;
import jakarta.validation.constraints.*;
import com.example.hotbyte.domain.OrderStatus;

public class OrderDto {

    private Long id;

    @NotNull(message = "User ID required")
    private Long userId;

    private List<OrderItemDto> items;

    private double totalAmount;

    private OrderStatus status;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<OrderItemDto> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDto> items) {
        this.items = items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}