package com.example.payment.api;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.Instant;

import com.example.payment.domain.Payment;

public class PaymentDtos {
    public record CreateRequest(@NotBlank String customerId, @NotNull @DecimalMin("1.00") BigDecimal amount,
            @NotBlank @Pattern(regexp = "[A-Z]{3}") String currency) {
    }

    public record PaymentResponse(Long id, String customerId, BigDecimal amount, String currency, String status,
            String failureCode, String failureMessage, Instant createdAt) {
        public static PaymentResponse from(Payment p) {
            return new PaymentResponse(p.getId(), p.getCustomerId(), p.getAmount(), p.getCurrency(), p.getStatus(),
                    p.getFailureCode(), p.getFailureMessage(), p.getCreatedAt());
        }
    }
}