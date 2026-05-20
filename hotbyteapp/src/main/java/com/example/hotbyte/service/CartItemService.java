package com.example.hotbyte.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.example.hotbyte.Exception.ResourceNotFoundException;
import com.example.hotbyte.entity.CartItem;
import com.example.hotbyte.repository.CartItemRepository;

@Service
public class CartItemService {

    @Autowired
    private CartItemRepository repo;

    public CartItem get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));
    }

    public List<CartItem> getAll() {
        return repo.findAll();
    }

    public CartItem updateQuantity(Long id, int qty) {

        if (qty <= 0) {
            throw new ResourceNotFoundException("Quantity must be greater than 0");
        }

        CartItem item = get(id);

        item.setQuantity(qty);

        item.setTotalPrice((long) (item.getFood().getPrice() * qty));

        return repo.save(item);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}