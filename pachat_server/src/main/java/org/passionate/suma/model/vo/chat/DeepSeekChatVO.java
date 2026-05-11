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
@Tag(name = "多轮记忆deepseek聊天vo")
@Data
@EqualsAndHashCode(callSuper = false)
public class DeepSeekChatVO extends ServiceBaseParamVO {
    @Schema(description = "模型响应内容")
    private String reply;
}
