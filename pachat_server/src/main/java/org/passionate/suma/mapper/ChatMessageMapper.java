package org.passionate.suma.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.passionate.suma.model.entity.ChatMessageEntity;

/**
 * @author Jiao Yinrui
 * @since 2025/6/17
 */
@Mapper
public interface ChatMessageMapper extends BaseMapper<ChatMessageEntity> {
}
