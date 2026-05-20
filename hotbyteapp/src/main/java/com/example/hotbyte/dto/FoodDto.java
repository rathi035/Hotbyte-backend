package com.example.hotbyte.dto;

import jakarta.validation.constraints.*;

public class FoodDto {

    private Long id;

    @NotBlank(message = "Food name required")
    private String name;

    @Positive(message = "Price must be greater than 0")
    private double price;

    @NotNull(message = "Restaurant ID required")
    private Long restaurantId;

    @NotNull(message = "Category ID required")
    private Long categoryId;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}