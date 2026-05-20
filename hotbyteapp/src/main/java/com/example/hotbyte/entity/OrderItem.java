package com.example.hotbyte.entity;

import jakarta.persistence.*;

@Entity
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;

    private double price;

    @ManyToOne
    private Order order;

    @ManyToOne
    private Food food;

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

    public Order getOrder() { 
    	return order;
    	}
    public void setOrder(Order order) {
    	this.order = order; 
    	}

    public Food getFood() { 
    	return food;
    	}
    public void setFood(Food food) {
    	this.food = food;
    	}
}