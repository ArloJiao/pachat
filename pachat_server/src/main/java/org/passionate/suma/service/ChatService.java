package org.passionate.suma.service;

import org.passionate.suma.model.bo.ChatBO;
import org.passionate.suma.model.vo.chat.ChatModeVO;
import org.passionate.suma.model.vo.chat.DeepSeekChatVO;

/**
 * @author Jiao Yinrui
 * @since 2025/6/12
 */
public interface ChatService {

    /**
     * 开始聊天模式（创建聊天会话）
     * @return json
     */
    ChatModeVO startChatMode(Long uid, String llmType);

    /**
     * 聊天接口
     * @return json
     */
    DeepSeekChatVO chatWithDeepSeek(ChatBO chatBO);
}
