package com.example.hotbyte.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private User user;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    private List<CartItem> items;

    private double total;

    public Long getId() { 
    	return id;
    	}
    public void setId(Long id) {
    	this.id = id;
    	}

    public User getUser() {
    	return user; 
    	}
    public void setUser(User user) { 
    	this.user = user;
    	}

    public List<CartItem> getItems() {
    	return items;
    	}
    public void setItems(List<CartItem> items) { 
    	this.items = items;
    	}

    public double getTotal() {
    	return total;
    	}
    public void setTotal(double total) {
    	this.total = total;
    	}
}