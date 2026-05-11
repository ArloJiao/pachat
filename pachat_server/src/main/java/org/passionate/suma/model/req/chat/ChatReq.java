package org.passionate.suma.model.req.chat;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;

/**
 * @author Jiao Yinrui
 * @since 2025/6/25
 */
@Data
@Tag(name = "聊天请求")
public class ChatReq {
    @Schema(description = "会话id")
    private String sessionId;
    @Schema(description = "用户提示词")
    private String userPrompt;
}
