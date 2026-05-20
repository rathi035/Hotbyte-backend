package com.example.hotbyte.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.hotbyte.entity.Payment;
import com.example.hotbyte.domain.PaymentStatus;
import com.example.hotbyte.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService service;

    @PostMapping("/pay")
    public Payment pay(@RequestParam Long orderId,
                       @RequestParam String method) {
        return service.makePayment(orderId, method);
    }

    @GetMapping("/{id}")
    public Payment get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping("/all")
    public List<Payment> getAll() {
        return service.getAll();
    }

    @PutMapping("/update/{id}")
    public Payment update(@PathVariable Long id,
                          @RequestParam PaymentStatus status) {
        return service.updateStatus(id, status);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Payment deleted";
    }
}