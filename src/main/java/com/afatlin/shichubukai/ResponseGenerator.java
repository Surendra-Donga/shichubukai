package com.afatlin.shichubukai;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class ResponseGenerator {
    private final AiService aiService;

    public ResponseGenerator(@Qualifier("gemini") AiService aiService) {
        this.aiService = aiService;
    }

    public String generateResponse(String prompt) {
        return aiService.generateResponse(prompt);
    }

    public void work() {
        // TODO Auto-generated method stub
        System.out.println("Working...");
        throw new UnsupportedOperationException("Unimplemented method 'work'");
    }
}
