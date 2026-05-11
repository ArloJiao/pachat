package org.passionate.suma.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;

/**
 * @author Jiao Yinrui
 * @since 2025/6/20
 */
@Tag(name = "ServiceBaseParamDTO", description = "服务基础返回参数")
@Data
public class ServiceBaseParamVO {
    @Schema(description = "状态码, 根据情况响应数字")
    private Integer Status;
    @Schema(description = "返回信息, 根据情况响应信息")
    private String Msg;
}
