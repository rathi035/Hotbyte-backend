package com.example.hotbyte.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.example.hotbyte.entity.*;
import com.example.hotbyte.domain.OrderStatus;
import com.example.hotbyte.repository.*;

import com.example.hotbyte.Exception.ResourceNotFoundException;
import com.example.hotbyte.Exception.BadRequestException;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private UserRepository userRepo;

    public Order placeOrder(Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Cart cart = cartRepo.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user id: " + userId));

        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new BadRequestException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(user);

     
        List<OrderItem> orderItems = cart.getItems().stream().map(ci -> {
            OrderItem oi = new OrderItem();
            oi.setFood(ci.getFood());
            oi.setQuantity(ci.getQuantity());
            oi.setPrice(ci.getTotalPrice());
            oi.setOrder(order);   // ✅ IMPORTANT FIX
            return oi;
        }).toList();

        order.setItems(orderItems);

     
        double total = cart.getItems().stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();

        order.setTotalAmount(total);
        order.setStatus(OrderStatus.PENDING);

        Order savedOrder = orderRepo.save(order);

        cart.getItems().clear();
        cartRepo.save(cart);

        return savedOrder;
    }

    public Order getOrder(Long id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    public List<Order> getAll() {
        return orderRepo.findAll();
    }

    public Order updateStatus(Long id, OrderStatus status) {

        Order order = getOrder(id);
        order.setStatus(status);

        return orderRepo.save(order);
    }

    public void delete(Long id) {

        Order order = getOrder(id); // ensures existence
        orderRepo.delete(order);
    }
}