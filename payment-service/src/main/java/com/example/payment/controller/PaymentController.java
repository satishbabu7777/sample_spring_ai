package com.example.payment.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.payment.service.PaymentService;
import com.example.payment.api.PaymentDtos;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaymentDtos.PaymentResponse create(@Valid @RequestBody PaymentDtos.CreateRequest request) {
        return service.create(request);
    }

    @GetMapping("/{id}")
    public PaymentDtos.PaymentResponse get(@PathVariable Long id) {
        return service.get(id);
    }
}