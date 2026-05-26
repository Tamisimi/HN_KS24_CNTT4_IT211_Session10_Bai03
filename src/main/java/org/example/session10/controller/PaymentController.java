package org.example.session10.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.session10.dto.CreateAccountDTO;
import org.example.session10.dto.CreateOrderDTO;
import org.example.session10.dto.PaymentRequestDTO;
import org.example.session10.entity.Order;
import org.example.session10.entity.UserAccount;
import org.example.session10.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/accounts")
    public ResponseEntity<UserAccount> createAccount(@RequestBody CreateAccountDTO dto) {
        return ResponseEntity.ok(paymentService.createAccount(dto));
    }

    @PostMapping("/orders")
    public ResponseEntity<Order> createOrder(@RequestBody CreateOrderDTO dto) {
        return ResponseEntity.ok(paymentService.createOrder(dto));
    }

    @PostMapping("/payment/pay")
    public ResponseEntity<String> processPayment(@RequestBody PaymentRequestDTO dto) {
        String result = paymentService.processPayment(dto);
        return ResponseEntity.ok(result);
    }
}