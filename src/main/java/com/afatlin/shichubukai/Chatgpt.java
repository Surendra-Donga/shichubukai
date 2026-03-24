package com.afatlin.shichubukai;

import org.springframework.stereotype.Service;

@Service("chatgpt")
public class Chatgpt implements AiService {
    @Override
    public String generateResponse(String prompt) {
        return "ChatGPT: Processing prompt '" + prompt + "'...";
    }
}
