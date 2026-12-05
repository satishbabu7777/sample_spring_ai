package com.example.paymentai.config;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.context.annotation.*;

@Configuration
public class MemoryConfig {
    
    @Bean
    public ChatMemory chatMemory() {

        // Create in-memory repository
        InMemoryChatMemoryRepository repository =
                new InMemoryChatMemoryRepository();

        // Configure conversation memory
        return MessageWindowChatMemory.builder()
                .chatMemoryRepository(repository)
                .maxMessages(20)
                .build();
    }

    @Bean
    public MessageChatMemoryAdvisor memoryAdvisor(
            ChatMemory chatMemory) {

        return MessageChatMemoryAdvisor.builder(chatMemory)
                .build();
    }
}