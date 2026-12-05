package com.example.payment.mcp;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import com.example.payment.api.PaymentDtos;
import com.example.payment.service.PaymentService;

@Component
public class PaymentMcpTools {
    private final PaymentService service;

    public PaymentMcpTools(PaymentService service) {
        this.service = service;
    }

    @McpTool(name = "get_payment_details", description = "Read payment status, amount, customer ID and failure reason by payment ID.")
    public PaymentDtos.PaymentResponse getPaymentDetails(
            @McpToolParam(description = "Numeric payment ID", required = true) Long paymentId) {
        return service.get(paymentId);
    }

    @McpTool(name = "check_refund_eligibility", description = "Return informational refund review guidance. This tool never executes a refund.")
    public String checkRefundEligibility(
            @McpToolParam(description = "Numeric payment ID", required = true) Long paymentId) {
        var p = service.get(paymentId);
        if ("SUCCESS".equals(p.status()))
            return "NOT_ELIGIBLE_BY_DEMO_RULE: successful payment; consult merchant policy for any refund.";
        if ("INSUFFICIENT_FUNDS".equals(p.failureCode()))
            return "REQUIRES_RECONCILIATION: verify bank debit and provider settlement before any refund decision.";
        return "MANUAL_REVIEW_REQUIRED: check payment provider and merchant policy.";
    }
}