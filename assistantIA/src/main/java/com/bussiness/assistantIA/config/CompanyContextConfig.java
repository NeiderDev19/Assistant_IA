package com.bussiness.assistantIA.config;

import java.beans.BeanProperty;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class CompanyContextConfig {

    @Bean
    public String companyContext() throws IOException {
        ClassPathResource resource =
                new ClassPathResource("company-context.txt");

        return new String(
                resource.getInputStream().readAllBytes(),
                StandardCharsets.UTF_8
        );
    }

}
