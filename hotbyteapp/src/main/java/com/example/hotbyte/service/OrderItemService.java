package com.example.hotbyte.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotbyte.entity.OrderItem;
import com.example.hotbyte.repository.OrderItemRepository;
import com.example.hotbyte.Exception.ResourceNotFoundException;
import com.example.hotbyte.Exception.BadRequestException;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository repo;

    public OrderItem get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order item not found with id: " + id));
    }

    public OrderItem updateQuantity(Long id, int qty) {

        if (qty <= 0) {
            throw new BadRequestException("Quantity must be greater than 0");
        }

        OrderItem item = get(id);

        item.setQuantity(qty);
        item.setPrice(item.getFood().getPrice() * qty);

        return repo.save(item);
    }

    public void delete(Long id) {

        OrderItem item = get(id); // ensures existence
        repo.delete(item);
    }
}