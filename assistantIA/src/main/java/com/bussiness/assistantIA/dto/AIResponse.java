package com.bussiness.assistantIA.dto;

public record AIResponse(
        String response,
        int inputTokens,
        int outputTokens,
        int totalTokens,
        double totalCost) {

}
