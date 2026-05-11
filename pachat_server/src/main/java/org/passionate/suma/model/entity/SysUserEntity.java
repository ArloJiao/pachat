package org.passionate.suma.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Jiao Yinrui
 * @date 2025/6/11
 */
@Data
@TableName("sys_user")
public class SysUserEntity {
    @Schema(description = "用户id")
    @TableId(value = "uid")
    private Long uid;
    @Schema(description = "用户名")
    @TableField(value = "username")
    private String username;
    @Schema(description = "密码")
    @TableField(value = "password")
    private String password;
}
