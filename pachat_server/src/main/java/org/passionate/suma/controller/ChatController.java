package org.passionate.suma.controller;

import cn.dev33.satoken.stp.StpUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.passionate.suma.model.bo.ChatBO;
import org.passionate.suma.model.req.chat.ChatReq;
import org.passionate.suma.model.resp.Resp;
import org.passionate.suma.model.vo.chat.ChatModeVO;
import org.passionate.suma.model.vo.chat.DeepSeekChatVO;
import org.passionate.suma.service.ChatService;
import org.springframework.web.bind.annotation.*;

/**
 * @author Jiao Yinrui
 * @since 2025/6/11
 */
@Slf4j
@Tag(name = "聊天")
@RequestMapping("/chat")
@RestController
public class ChatController {

    @Resource
    private ChatService chatService;

    //    private final ChatClient chatClient;
//
//    public ChatController(ChatClient.Builder builder) {
//        this.chatClient = builder.build();
//    }
    @Operation(description = "获取可用模型")
    @GetMapping("/models")
    public Object getAvailableModels() {
        log.info("获取可用模型");
        log.info("token:{}", StpUtil.getTokenValue());
        return "DeepSeek, ChatGPT, Qwen";
    }

//    @Operation(summary = "单次聊天（不含记忆功能）")
//    @GetMapping("/singleChat")
//    public String singleChat(@RequestParam String prompt) {
//        return this.chatClient.prompt()
//                .user(prompt)
//                .call()
//                .content();
//    }

    @Operation(summary = "选择大模型，开始多轮聊天模式")
    @GetMapping("/session/mode/start/{llmType}")
    public Resp startChatModeByLLMType(@PathVariable("llmType") String llmType) {
        Resp resp = new Resp();
        // 从token中解析出uid
        long uid = StpUtil.getLoginIdAsLong();
        ChatModeVO chatModeVO = chatService.startChatMode(uid, llmType);
        resp.setStatus(chatModeVO.getStatus());
        resp.setMsg(chatModeVO.getMsg());
        resp.data("sessionId", chatModeVO.getSessionId());
        return resp;
    }


    @Operation(summary = "聊天模式下发送消息（多轮记忆）")
    @GetMapping("/with/deepseek")
    public Resp memoryChatWithDeepSeek(@RequestBody ChatReq chatReq) {
        Resp resp = new Resp();
        // 获取当前聊天会话，如果该sessionId在库中不存在则表示该会话为新会话
        DeepSeekChatVO vo = chatService.chatWithDeepSeek(
                new ChatBO(chatReq.getSessionId(), chatReq.getUserPrompt()));
        resp.setStatus(vo.getStatus());
        resp.setMsg(vo.getMsg());
        resp.data("reply", vo.getReply());
        return resp;
    }
}
