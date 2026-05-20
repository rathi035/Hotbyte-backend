package com.example.hotbyte.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.example.hotbyte.domain.PaymentStatus;
import com.example.hotbyte.entity.Order;
import com.example.hotbyte.entity.Payment;
import com.example.hotbyte.repository.OrderRepository;
import com.example.hotbyte.repository.PaymentRepository;

import com.example.hotbyte.Exception.ResourceNotFoundException;
import com.example.hotbyte.Exception.BadRequestException;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepo;

    @Autowired
    private OrderRepository orderRepo;

    public Payment makePayment(Long orderId, String method) {

        if (method == null || method.isBlank()) {
            throw new BadRequestException("Payment method required");
        }

        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

        paymentRepo.findByOrderId(orderId)
                .ifPresent(p -> {
                    throw new BadRequestException("Payment already exists for this order");
                });

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setMethod(method);
        payment.setAmount(order.getTotalAmount());
        payment.setStatus(PaymentStatus.SUCCESS);

        return paymentRepo.save(payment);
    }
    public Payment get(Long id) {
        return paymentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
    }

    public List<Payment> getAll() {
        return paymentRepo.findAll();
    }

    public Payment updateStatus(Long id, PaymentStatus status) {

        Payment payment = get(id);
        payment.setStatus(status);

        return paymentRepo.save(payment);
    }

    public void delete(Long id) {
        Payment payment = get(id); // ensure exists
        paymentRepo.delete(payment);
    }
}