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
@EqualsAndHashCode(callSuper = false)
@Data
@Tag(name = "RegisterVO", description = "注册vo")
public class RegisterVO extends ServiceBaseParamVO {
    @Schema(description = "注册用户id")
    private Long registerUid;
    @Schema(description = "注册用户名")
    private String registerUsername;
}
