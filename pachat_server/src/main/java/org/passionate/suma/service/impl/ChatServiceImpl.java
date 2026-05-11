package org.passionate.suma.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.passionate.suma.mapper.ChatMessageMapper;
import org.passionate.suma.mapper.ChatSessionMetadataMapper;
import org.passionate.suma.model.bo.ChatBO;
import org.passionate.suma.model.entity.ChatMessageEntity;
import org.passionate.suma.model.entity.ChatSessionMetadataEntity;
import org.passionate.suma.model.enumeration.ChatLlmType;
import org.passionate.suma.model.enumeration.ChatRoleType;
import org.passionate.suma.model.vo.chat.ChatModeVO;
import org.passionate.suma.model.vo.chat.DeepSeekChatVO;
import org.passionate.suma.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.stereotype.Service;

import java.util.UUID;


/**
 * @author Jiao Yinrui
 * @since 2025/6/12
 */
@Slf4j
@Service
public class ChatServiceImpl implements ChatService {

    @Resource
    private DeepSeekLLMService deepSeekLLMService;
    @Resource
    private ChatSessionMetadataMapper chatSessionMetadataMapper;
    @Resource
    private ChatMessageMapper chatMessageMapper;

    @Override
    public ChatModeVO startChatMode(Long uid, String llmType) {
        ChatModeVO chatModeVO = new ChatModeVO();
        // 使用uid创建一个新的与用户相关的聊天session
        // 创建对应type的ChatClient
        ChatSessionMetadataEntity session = new ChatSessionMetadataEntity();
        String sessionId = UUID.randomUUID().toString();
        session.setSessionId(sessionId);
        session.setUid(uid);

        // 检查llm类型
        log.info("选择的llm类型: {}", llmType);
        if (!llmType.equals(ChatLlmType.DEEP_SEEK.getValue())) {
            chatModeVO.setStatus(-1);
            chatModeVO.setMsg("不支持的llm类型");
            return chatModeVO;
        }
        switch(llmType) {
            case "ds":
                session.setChatLlmType(ChatLlmType.DEEP_SEEK.getCode());
                break;
            case "gpt":
                session.setChatLlmType(ChatLlmType.CHATGPT.getCode());
                break;
            case "qw":
                session.setChatLlmType(ChatLlmType.QWEN.getCode());
                break;
        }
        chatSessionMetadataMapper.insert(session);
        chatModeVO.setSessionId(sessionId);
        chatModeVO.setStatus(0);
        chatModeVO.setMsg("会话创建成功");
        return chatModeVO;
    }

    @Override
    public DeepSeekChatVO chatWithDeepSeek(ChatBO chatBO) {
        DeepSeekChatVO deepSeekChatVO = new DeepSeekChatVO();
        if (StringUtils.isBlank(chatBO.getUserPrompt())){
            deepSeekChatVO.setStatus(-1);
            deepSeekChatVO.setMsg("用户提示词不能为空");
            return deepSeekChatVO;
        }
        // 获取deepSeek会话Client
        ChatClient chatClient = deepSeekLLMService.getChatClient(chatBO.getSessionId());
        // 判断会话是否存在
        ChatSessionMetadataEntity session = chatSessionMetadataMapper
                .selectOne(Wrappers.<ChatSessionMetadataEntity>lambdaQuery()
                .eq(ChatSessionMetadataEntity::getSessionId, chatBO.getSessionId()));
        if (ObjectUtil.isNull(session)) {
            deepSeekChatVO.setStatus(-1);
            deepSeekChatVO.setMsg("系统异常，会话不存在");
            return deepSeekChatVO;
        }
        log.info("当前会话sessionId: {}", chatBO.getSessionId());
        log.info("发送消息: {}", chatBO.getUserPrompt());
        ChatResponse chatResponse = chatClient.prompt()
                .user(chatBO.getUserPrompt())
                .call()
                .chatResponse();
        log.info("DS回复: {}", chatResponse);
        if (ObjectUtil.isNotNull(chatResponse)) {
            // 存储用户消息
            ChatMessageEntity promptEntity = new ChatMessageEntity();
            promptEntity.setMessage(chatBO.getUserPrompt());
            promptEntity.setSessionId(chatBO.getSessionId());
            promptEntity.setRole(ChatRoleType.USER);
            chatMessageMapper.insert(promptEntity);
            // 将接受到的消息存历史消息
            String content = chatResponse.getResult().getOutput().getText();
            ChatMessageEntity replyEntity = new ChatMessageEntity();
            replyEntity.setMessage(content);
            replyEntity.setSessionId(chatBO.getSessionId());
            replyEntity.setRole(ChatRoleType.ASSISTANT);
            chatMessageMapper.insert(replyEntity);

            deepSeekChatVO.setStatus(0);
            deepSeekChatVO.setMsg("发送成功");
            deepSeekChatVO.setReply(content);
            return deepSeekChatVO;
        }
        if (ObjectUtil.isNull(chatResponse)) {
            deepSeekChatVO.setStatus(-1);
            deepSeekChatVO.setMsg("系统异常，未接受到消息内容");
            return deepSeekChatVO;
        }

        deepSeekChatVO.setStatus(-1);
        deepSeekChatVO.setMsg("系统异常");
        return deepSeekChatVO;
    }
}
