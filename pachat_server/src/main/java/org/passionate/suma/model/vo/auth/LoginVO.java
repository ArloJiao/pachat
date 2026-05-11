package org.passionate.suma.model.vo.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.passionate.suma.model.vo.ServiceBaseParamVO;

/**
 * @author Jiao Yinrui
 * @since 2025/6/20
 */
@Tag(name = "登录vo")
@Data
@EqualsAndHashCode(callSuper = false)
public class LoginVO extends ServiceBaseParamVO {
    @Schema(description = "token令牌")
    private String token;
}
