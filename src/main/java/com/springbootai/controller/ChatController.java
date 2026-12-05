package com.springbootai.controller;

import com.springbootai.dto.ChatRequest;
import com.springbootai.dto.ChatResponse;
import com.springbootai.service.ChatService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        return chatService.chat(request.message());
    }

    @GetMapping("/sample")
    public ChatResponse sampleChat() {
        return chatService.chat("Explain Spring Boot in one sentence.");
    }
}
