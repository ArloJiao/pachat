package org.passionate.suma.model.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Jiao Yinrui
 * @since 2025/6/20
 */
@Data
@Tag(name = "BaseResp", description = "基础响应")
public class Resp {
    @Schema(description = "状态码", example = "0 / -1")
    private Integer status;
    @Schema(description = "响应信息")
    private String msg;
    @Schema(description = "响应数据")
    private Map<String, Object> data = new HashMap<>(16);
    @Schema(description = "时间戳")
    private LocalDateTime timestamp = LocalDateTime.now();

    public Resp data(String key, Object value) {
        this.data.put(key, value);
        return this;
    }
}
