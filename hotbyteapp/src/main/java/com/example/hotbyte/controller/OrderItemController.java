package com.example.hotbyte.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.hotbyte.entity.OrderItem;
import com.example.hotbyte.service.OrderItemService;

@RestController
@RequestMapping("/order-item")
public class OrderItemController {

    @Autowired
    private OrderItemService service;

    @GetMapping("/{id}")
    public OrderItem get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/update/{id}")
    public OrderItem update(@PathVariable Long id,
                            @RequestParam int qty) {
        return service.updateQuantity(id, qty);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Order item deleted";
    }
}