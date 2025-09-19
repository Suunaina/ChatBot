package com.chatbot.chatbot_web;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final ChatBot bot = new ChatBot("faqs.txt");
    // 👈 Pass the FAQ file path here

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        return bot.getResponse(message);
    }
}
