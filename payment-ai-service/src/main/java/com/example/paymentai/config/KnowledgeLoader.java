package com.example.paymentai.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;

import com.example.paymentai.rag.PolicyRagService;

@Configuration
public class KnowledgeLoader {
    @Bean
    CommandLineRunner seedPolicies(PolicyRagService service) {
        return args -> service.ingest();
    }
}