package com.example.hotbyte.entity;

import jakarta.persistence.*;

@Entity
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;
    private Long totalPrice;
    private double price;

    @ManyToOne
    private Cart cart;

    @ManyToOne
    private Food food;
    public Long getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Long totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Long getId() { 
    	return id;
    	}
    public void setId(Long id) {
    	this.id = id; 
    	}

    public int getQuantity() {
    	return quantity;
    	}
    public void setQuantity(int quantity) {
    	this.quantity = quantity;
    	}

    public double getPrice() { 
    	return price; 
    	}
    public void setPrice(double price) { 
    	this.price = price;
    	}

    public Cart getCart() { 
    	return cart; 
    	}
    public void setCart(Cart cart) { 
    	this.cart = cart;
    	}

    public Food getFood() { 
    	return food;
    	}
    public void setFood(Food food) {
    	this.food = food;
    	}
}