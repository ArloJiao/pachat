package org.passionate.suma.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author Jiao Yinrui
 * @since 2025/6/13
 */
@Data
@Schema(description = "聊天会话元数据")
@TableName("chat_session_metadata")
public class ChatSessionMetadataEntity {
    @TableId
    private Long id;

    @Schema(description = "会话id")
    @TableField("session_id")
    private String sessionId;

    @Schema(description = "用户id")
    @TableField("uid")
    private Long uid;

    @Schema(description = "聊天大模型类型 --枚举 CHATGPT DEEPSEEK QWEN")
    @TableField("chat_llm_type")
    private String chatLlmType;

    @Schema(description = "创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @TableField("update_time")
    private LocalDateTime updateTime;
}
