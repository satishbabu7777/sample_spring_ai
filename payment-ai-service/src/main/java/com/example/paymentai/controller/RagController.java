package com.example.paymentai.controller;

import com.example.paymentai.api.ApiDtos;
import com.example.paymentai.rag.PolicyRagService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai/rag")
public class RagController {

    private final PolicyRagService ragService;

    public RagController(PolicyRagService ragService) {
        this.ragService = ragService;
    }

    // API 1: Ingest policy documents
    @PostMapping("/ingest")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String ingestPolicies() {

        ragService.ingest();

        return "Policy documents ingested into the vector store.";
    }

    // API 2: Search relevant policy documents
    @PostMapping("/search")
    public ApiDtos.RagSearchResponse search(
            @Valid @RequestBody ApiDtos.RagSearchRequest request) {

        String context =
                ragService.retrieve(request.question());

        return new ApiDtos.RagSearchResponse(
                request.question(),
                context
        );
    }
}
