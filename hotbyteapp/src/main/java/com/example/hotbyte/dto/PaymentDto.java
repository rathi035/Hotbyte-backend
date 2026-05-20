package com.example.hotbyte.dto;

import jakarta.validation.constraints.*;
import com.example.hotbyte.domain.PaymentStatus;

public class PaymentDto {

    private Long id;

    @NotNull(message = "Order ID required")
    private Long orderId;

    @NotBlank(message = "Payment method required")
    private String method;

    private double amount;

    private PaymentStatus status;
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}