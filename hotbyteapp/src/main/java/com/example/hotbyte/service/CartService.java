package com.example.hotbyte.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.example.hotbyte.Exception.ResourceNotFoundException;
import com.example.hotbyte.entity.Cart;
import com.example.hotbyte.entity.Food;
import com.example.hotbyte.entity.User;
import com.example.hotbyte.entity.CartItem;
import com.example.hotbyte.repository.UserRepository;
import com.example.hotbyte.repository.FoodRepository;
import com.example.hotbyte.repository.CartItemRepository;
import com.example.hotbyte.repository.CartRepository;


@Service
public class CartService {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private CartItemRepository cartItemRepo;

    @Autowired
    private FoodRepository foodRepo;

    @Autowired
    private UserRepository userRepo;

    public Cart addToCart(Long userId, Long foodId, int qty) {

        if (qty <= 0) {
            throw new ResourceNotFoundException("Quantity must be greater than 0");
        }

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Cart cart = cartRepo.findByUserId(userId)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepo.save(newCart);
                });

        Food food = foodRepo.findById(foodId)
                .orElseThrow(() -> new ResourceNotFoundException("Food not found"));

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setFood(food);
        item.setQuantity(qty);
        item.setTotalPrice((long)(food.getPrice() * qty));

        cartItemRepo.save(item);

        return cart;
    }

    public Cart getCart(Long userId) {
        return cartRepo.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));
    }

    public void clearCart(Long userId) {

        Cart cart = getCart(userId);

        cart.getItems().clear();
        cartRepo.save(cart);
    }
    public List<Cart> getAll() {
        return cartRepo.findAll();
    }
}