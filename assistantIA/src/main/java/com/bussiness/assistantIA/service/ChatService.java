package com.bussiness.assistantIA.service;

import org.springframework.stereotype.Service;

import com.bussiness.assistantIA.dto.AIResponse;
import com.bussiness.assistantIA.iService.AIService;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor
public class ChatService {

    private final AIService aiService;

    public AIResponse processMessage(String message) {
        // Aquí puedes implementar la lógica para procesar el mensaje y generar una respuesta
        return aiService.generateResponse(message);

    }

}
