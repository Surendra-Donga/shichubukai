package com.afatlin.shichubukai;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service("gemini")
public class Gemini implements AiService {
    @Value("${Shichubuaki.country}")
    private String country;

    @Value("${Shichubuaki.isActive}")
    private boolean isActive;

    @Value("${Shicubukai.array}")
    private List<String> array;

    @Override
    public String generateResponse(String prompt) {
        System.out.println("Gemini is analyzing the prompt for " + country + ": " + prompt);
        return "Gemini: Analyzing prompt '" + prompt + "'...";
    }
}
