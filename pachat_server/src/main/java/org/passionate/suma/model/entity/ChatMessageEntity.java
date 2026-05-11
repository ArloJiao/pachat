package org.passionate.suma.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.passionate.suma.model.enumeration.ChatRoleType;

import java.time.LocalDateTime;

/**
 * @author Jiao Yinrui
 * @since 2025/6/13
 */
@Data
@Schema(description = "聊天消息")
@TableName("chat_prompt")
public class ChatMessageEntity {

    @TableId
    private Long id;

    @Schema(description = "会话id")
    @TableField("session_id")
    private String sessionId;

    @Schema(description = "消息")
    @TableField("message")
    private String message;

    @Schema(description = "时间戳")
    @TableField("timestamp")
    private LocalDateTime timestamp;

    @Schema(description = "消息角色（ user / assistant / system）")
    @TableField("role")
    private ChatRoleType role;
}
