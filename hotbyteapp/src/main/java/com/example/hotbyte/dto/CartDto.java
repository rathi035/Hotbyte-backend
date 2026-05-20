package com.example.hotbyte.dto;

import java.util.List;
import jakarta.validation.constraints.*;

public class CartDto {

    private Long id;

    @NotNull(message = "User ID required")
    private Long userId;

    private List<CartItemDto> items;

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

    public List<CartItemDto> getItems() {
        return items;
    }

    public void setItems(List<CartItemDto> items) {
        this.items = items;
    }
}