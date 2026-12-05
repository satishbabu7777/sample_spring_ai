package com.example.paymentai.api;

import jakarta.validation.constraints.*;

public class ApiDtos {

    public record AnalyzeRequest(@NotNull Long paymentId,
            @NotBlank String conversationId,
            @NotBlank String question) {
    }

    public record AnalysisResponse(Long paymentId, String paymentStatus, String failureReason,
            String refundReviewStatus, String recommendedNextStep, String customerFriendlyExplanation,
            String policyBasis) {
    }

    public record RagSearchRequest(
            @NotBlank String question) {
    }

    public record RagSearchResponse(
            String question,
            String retrievedPolicyContext) {
    }

}