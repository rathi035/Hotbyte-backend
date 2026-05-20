package com.example.hotbyte.entity;

import jakarta.persistence.*;
import java.util.List;
import com.example.hotbyte.domain.OrderStatus;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double totalAmount;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @ManyToOne
    private User user;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;

    public Long getId() {
    	return id; 
    	}
    public void setId(Long id) {
    	this.id = id;
    	}

    public double getTotalAmount() {
    	return totalAmount;
    	}
    public void setTotalAmount(double totalAmount) {
    	this.totalAmount = totalAmount;
    	}

    public OrderStatus getStatus() {
    	return status;
    	}
    public void setStatus(OrderStatus status) { 
    	this.status = status;
    	}

    public User getUser() {
    	return user; 
    	}
    public void setUser(User user) { 
    	this.user = user;
    	}

    public List<OrderItem> getItems() {
    	return items;
    	}
    public void setItems(List<OrderItem> items) { 
    	this.items = items; 
    	}
}