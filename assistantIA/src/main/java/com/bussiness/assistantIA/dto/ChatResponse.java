package com.bussiness.assistantIA.dto;

public record ChatResponse(String response,int inputTokens,int outputTokens,int totalTokens,double totalCost) {

}
