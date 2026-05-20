package com.example.hotbyte.dto;

import jakarta.validation.constraints.*;

public class CartItemDto {

    private Long id;

    @NotNull(message = "Food ID required")
    private Long foodId;

    @Positive(message = "Quantity must be greater than 0")
    private int quantity;

    private double totalPrice;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFoodId() {
        return foodId;
    }

    public void setFoodId(Long foodId) {
        this.foodId = foodId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}