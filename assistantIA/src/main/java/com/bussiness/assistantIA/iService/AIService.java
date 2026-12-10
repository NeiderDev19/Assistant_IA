package com.bussiness.assistantIA.iService;

import com.bussiness.assistantIA.dto.AIResponse;

public interface AIService {

    AIResponse generateResponse(String message);

}
