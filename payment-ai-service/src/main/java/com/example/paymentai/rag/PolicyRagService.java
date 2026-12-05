package com.example.paymentai.rag;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PolicyRagService {

    private final VectorStore vectorStore;

    public PolicyRagService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    // Step 1: Ingest policy documents into vector database
    public void ingest() {

        List<Document> documents = List.of(

                new Document(
                        """
                                Refund policy:
                                For a failed payment, first verify the final status
                                with the payment provider.

                                If the bank account was debited but the merchant
                                did not receive confirmation, reconcile with
                                the provider.

                                Do not promise an immediate refund.
                                Reversal time depends on payment method,
                                issuer bank and provider confirmation.
                                """,
                        Map.of(
                                "category", "refund-policy",
                                "version", "1")),

                new Document(
                        """
                                Insufficient funds policy:
                                An insufficient funds decline means the issuer
                                or payment network did not approve the payment.

                                The customer should verify available balance
                                and bank restrictions before retrying.

                                Do not claim funds were captured unless
                                provider settlement data confirms it.

                                If the customer reports a debit despite failed
                                status, route for reconciliation.
                                """,
                        Map.of(
                                "category", "failure-policy",
                                "version", "1")),

                new Document(
                        """
                                Customer support policy:
                                Ask for payment reference and approximate
                                transaction time.

                                Never request full card number, CVV, PIN,
                                password or OTP.

                                Escalate unresolved debit-versus-failure
                                cases to payment operations.
                                """,
                        Map.of(
                                "category", "support-policy",
                                "version", "1")));

        // Spring AI generates embeddings and stores documents
        // through the configured VectorStore.
        vectorStore.add(documents);
    }

    // Step 2: Search relevant policy documents
    public String retrieve(String question) {

        SearchRequest searchRequest = SearchRequest.builder()
                .query(question)
                .topK(4)
                .build();

        List<Document> documents = vectorStore.similaritySearch(searchRequest);

        if (documents == null || documents.isEmpty()) {
            return "No matching policy documents were retrieved.";
        }

        // Step 3: Combine retrieved documents into context
        return documents.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n---\n"));
    }
}
