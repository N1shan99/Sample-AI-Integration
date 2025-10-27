package com.image.aiverifier.controller;

import com.image.aiverifier.service.OpenAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private OpenAIService openAIService;

    @GetMapping
    public String chat(@RequestParam String prompt) {
        return openAIService.askQuestion(prompt);
    }
}
