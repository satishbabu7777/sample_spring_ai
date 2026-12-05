package com.example.payment.service;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.example.payment.domain.Payment;
import com.example.payment.repository.PaymentRepository;
import com.example.payment.api.PaymentDtos;

import java.math.BigDecimal;

@Service
public class PaymentService {
  private final PaymentRepository repo;

  public PaymentService(PaymentRepository repo) {
    this.repo = repo;
  }

  public PaymentDtos.PaymentResponse create(PaymentDtos.CreateRequest r) {
    boolean failed = r.amount().compareTo(new BigDecimal("20000")) > 0;
    Payment p = new Payment(r.customerId(), r.amount(), r.currency(), failed ? "FAILED" : "SUCCESS",
        failed ? "INSUFFICIENT_FUNDS" : null, failed ? "Mock bank gateway declined the transaction." : null);
    return PaymentDtos.PaymentResponse.from(repo.save(p));
  }

  public PaymentDtos.PaymentResponse get(Long id) {
    return repo.findById(id).map(PaymentDtos.PaymentResponse::from)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found: " + id));
  }
}