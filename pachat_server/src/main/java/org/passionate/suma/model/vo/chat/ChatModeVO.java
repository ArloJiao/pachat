package org.passionate.suma.model.vo.chat;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.passionate.suma.model.vo.ServiceBaseParamVO;

/**
 * @author Jiao Yinrui
 * @since 2025/6/23
 */
@Tag(name = "聊天模式vo")
@Data
@EqualsAndHashCode(callSuper = false)
public class ChatModeVO extends ServiceBaseParamVO {
    @Schema(description = "会话id")
    private String sessionId;
}
