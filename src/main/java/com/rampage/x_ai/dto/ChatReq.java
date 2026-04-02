package com.rampage.x_ai.dto;

import lombok.Data;

@Data
public class ChatReq {
    /**
     * 会话ID
     */
    private String conversationId;

    /**
     * 用户信息
     */
    private String userMessage;
}
