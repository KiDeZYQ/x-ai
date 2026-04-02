package com.rampage.x_ai.controller;

import com.rampage.x_ai.dto.ChatReq;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * 聊天controller
 * @author ziyuqi
 */
@RestController
@RequestMapping("/chat/")
public class ChatController {
    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    /**
     * 获取会话ID
     * @return 会话ID
     */
    @GetMapping("/conversation-id")
    public String getConversationId() {
        return UUID.randomUUID().toString();
    }

    @PostMapping("/ai")
    public void generation(@RequestBody @Validated ChatReq chatReq) {
        String msg =  this.chatClient.prompt()
                .user(chatReq.getUserMessage())
                .call()
                .content();
    }
}
