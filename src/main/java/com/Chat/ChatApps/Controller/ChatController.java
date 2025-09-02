package com.Chat.ChatApps.Controller;

import com.Chat.ChatApps.Model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatController {

    @MessageMapping("/sendMessage")     // client -> /app/sendMessage
    @SendTo("/topic/message")           // server -> /topic/message
    public ChatMessage sendMessage(ChatMessage message) {
        return message;
    }

    @GetMapping("chat")
    public String Chat(){
        return "chat";
    }
}
