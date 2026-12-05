package com.example.springbootai.service;

import com.example.springbootai.dto.ChatResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public ChatResponse chat(String message) {
        String answer = chatClient.prompt()
                .user(message)
                .call()
                .content();
        return new ChatResponse(answer);
    }
}

