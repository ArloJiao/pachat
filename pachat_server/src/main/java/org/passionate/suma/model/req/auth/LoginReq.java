package org.passionate.suma.model.req.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;

/**
 * @author Jiao Yinrui
 * @since 2025/6/20
 */
@Data
@Tag(name = "LoginReq", description = "登录请求")
public class LoginReq {
    @Schema(description = "用户名")
    private String username;
    @Schema(description = "密码")
    private String password;
}
