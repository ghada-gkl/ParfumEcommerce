package com.example.demo.controller;

import com.example.demo.domain.Payment;
import com.example.demo.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/order/{orderId}")
    public ResponseEntity<Payment> create(@PathVariable Long orderId){
        return ResponseEntity.ok(paymentService.createPayment(orderId));
    }

    @PostMapping("/{paymentId}/paid")
    public ResponseEntity<Payment> markPaid(@PathVariable Long paymentId){
        return ResponseEntity.ok(paymentService.markPaid(paymentId));
    }
}
