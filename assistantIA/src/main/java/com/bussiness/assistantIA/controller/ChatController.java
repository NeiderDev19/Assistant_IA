package com.bussiness.assistantIA.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bussiness.assistantIA.dto.AIResponse;
import com.bussiness.assistantIA.dto.ChatRequest;
import com.bussiness.assistantIA.dto.ChatResponse;
import com.bussiness.assistantIA.service.ChatService;

import lombok.AllArgsConstructor;

@RestController 
@RequestMapping ("/api/chat")
@AllArgsConstructor 
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request){
        AIResponse aiResponse = chatService.processMessage(request.message());

        return new ChatResponse(aiResponse.response(), aiResponse.inputTokens(), aiResponse.outputTokens(), aiResponse.totalTokens(), aiResponse.totalCost());
    }

    
}
