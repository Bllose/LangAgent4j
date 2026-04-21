package com.bllose.langchain4j.controller;

import com.bllose.langchain4j.dto.ChatRequest;
import com.bllose.langchain4j.dto.ChatResponse;
import dev.langchain4j.model.chat.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    @Qualifier("anthropicChatModel")
    private ChatModel anthropicChatModel;

    @Autowired
    @Qualifier("openaiChatModel")
    private ChatModel openaiChatModel;

    @PostMapping("/anthropic")
    public Mono<ChatResponse> anthropic(@RequestBody ChatRequest request) {
        return Mono.fromCallable(() -> {
            String response = anthropicChatModel.chat(request.getMessage());
            ChatResponse responseObj = new ChatResponse();
            responseObj.setMessage(response);
            return responseObj;
        });
    }

    @PostMapping("/openai")
    public Mono<ChatResponse> openai(@RequestBody ChatRequest request) {
        return Mono.fromCallable(() -> {
            String response = openaiChatModel.chat(request.getMessage());
            ChatResponse responseObj = new ChatResponse();
            responseObj.setMessage(response);
            return responseObj;
        });
    }
}

