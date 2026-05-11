package org.passionate.suma.service;

import org.springframework.ai.chat.client.ChatClient;

/**
 * @author Jiao Yinrui
 * @date 2025/6/13
 */
public interface LLMService {
    /**
     * 获取ChatClient
     * @return chatClient
     */
    ChatClient getChatClient(String sessionId);
}
