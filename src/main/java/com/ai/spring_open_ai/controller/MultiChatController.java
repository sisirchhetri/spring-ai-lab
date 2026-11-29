package com.ai.spring_open_ai.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.spring_open_ai.service.MultiModalChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/multi-modal/api/chat")
public class MultiChatController {

    private final MultiModalChatService multiModalChatService;

    MultiChatController(MultiModalChatService multiModalChatService) {
        this.multiModalChatService = multiModalChatService;
    }


    @GetMapping("/openai")
    public String chatWithOpenAI(@RequestParam String param) {
        return multiModalChatService.chatWithOpenAILLM(param);
    }

    @GetMapping("/ollama")
    public String getMethodName(@RequestParam String param) {
        return multiModalChatService.chatWithOllamaLLM(param);
    
    }

}
