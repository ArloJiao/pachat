package org.passionate.suma.model.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 聊天业务类
 * @author Jiao Yinrui
 * @since 2025/6/17
 */
@Data
@AllArgsConstructor
public class ChatBO {
    @Schema(description = "会话id")
    private String sessionId;
    @Schema(description = "用户提示词")
    private String userPrompt;
}
