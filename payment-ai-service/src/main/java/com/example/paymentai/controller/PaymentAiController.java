package com.example.paymentai.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.paymentai.api.ApiDtos;
import com.example.paymentai.rag.PolicyRagService;
import com.example.paymentai.service.PaymentAnalysisService;

@RestController
@RequestMapping("/api/ai")
public class PaymentAiController {
    private final PaymentAnalysisService analysis;
    private final PolicyRagService policies;

    public PaymentAiController(PaymentAnalysisService analysis, PolicyRagService policies) {
        this.analysis = analysis;
        this.policies = policies;
    }

    @PostMapping("/payments/analyze")
    public ApiDtos.AnalysisResponse analyze(@Valid @RequestBody ApiDtos.AnalyzeRequest request) {
        return analysis.analyze(request);
    }

    @PostMapping("/knowledge/ingest")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String ingest() {
        policies.ingest();
        return "Policy documents added to pgvector.";
    }
}