package com.bussiness.assistantIA.config;

import java.beans.BeanProperty;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration 
public class OpenAIConfig {

    @Bean
    public RestClient openAIClient(){
        return RestClient.builder().baseUrl("https://api.openai.com/v1").build();
    }

}
