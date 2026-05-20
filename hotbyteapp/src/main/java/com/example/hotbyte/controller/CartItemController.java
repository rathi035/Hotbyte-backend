package com.example.hotbyte.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.hotbyte.entity.CartItem;
import com.example.hotbyte.service.CartItemService;

@RestController
@RequestMapping("/cart-item")
public class CartItemController {

    @Autowired
    private CartItemService service;

    @GetMapping("/{id}")
    public CartItem get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping("/all")
    public List<CartItem> getAll() {
        return service.getAll();
    }

    @PutMapping("/update/{id}")
    public CartItem update(@PathVariable Long id,
                           @RequestParam int qty) {
        return service.updateQuantity(id, qty);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Cart item deleted";
    }
}