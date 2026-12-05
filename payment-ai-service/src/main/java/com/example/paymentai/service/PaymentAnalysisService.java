package com.example.paymentai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

import com.example.paymentai.api.ApiDtos;
import com.example.paymentai.rag.PolicyRagService;

@Service
public class PaymentAnalysisService {
  private final ChatClient chat;
  private final PolicyRagService policies;
  private final ToolCallbackProvider mcpTools;

  public PaymentAnalysisService(ChatClient.Builder builder, MessageChatMemoryAdvisor memoryAdvisor,
      PolicyRagService policies, ToolCallbackProvider mcpTools) {
    this.chat = builder.defaultAdvisors(memoryAdvisor).build();
    this.policies = policies;
    this.mcpTools = mcpTools;
  }

  public ApiDtos.AnalysisResponse analyze(ApiDtos.AnalyzeRequest request) {
    String policyContext = policies.retrieve(request.question());
    String system = """
        You are a payment support assistant. Use MCP tools to retrieve the payment and check the informational refund review status.
        Use only the retrieved policy context for policy statements. Never invent payment status, bank settlement status or refund timelines.
        If evidence is insufficient, recommend manual reconciliation. Never claim a refund has been executed.
        Never request full card number, CVV, PIN, password or OTP. Return the requested structured response.
        Retrieved policy context:
        """
        + policyContext;
    return chat.prompt().system(system)
        .user("Payment ID: " + request.paymentId() + ". Customer question: " + request.question() +
            ". Call get_payment_details and check_refund_eligibility for this payment ID before answering.")
        .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, request.conversationId()))
        .tools(mcpTools.getToolCallbacks())
        .call().entity(ApiDtos.AnalysisResponse.class);
  }
}