package com.example.hotbyte.entity;

import jakarta.persistence.*;
import com.example.hotbyte.domain.PaymentStatus;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;

    private String method; 

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @OneToOne
    private Order order;

    public Long getId() { 
    	return id; 
    	}
    public void setId(Long id) { 
    	this.id = id; 
    	}

    public double getAmount() {
    	return amount; 
    	}
    public void setAmount(double amount) {
    	this.amount = amount;
    	}

    public String getMethod() { 
    	return method;
    	}
    public void setMethod(String method) {
    	this.method = method;
    	}

    public PaymentStatus getStatus() {
    	return status;
    	}
    public void setStatus(PaymentStatus status) {
    	this.status = status;
    	}

    public Order getOrder() { 
    	return order;
    	}
    public void setOrder(Order order) {
    	this.order = order;
    	}
}