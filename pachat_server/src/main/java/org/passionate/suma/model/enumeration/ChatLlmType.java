package org.passionate.suma.model.enumeration;

import lombok.Getter;

/**
 * @author Jiao Yinrui
 * @since 2025/6/17
 */
@Getter
public enum ChatLlmType {
    CHATGPT("CHATGPT","gpt"),
    DEEP_SEEK("DEEP_SEEK","ds"),
    QWEN("QWEN", "qw");

    ChatLlmType(String code,String value) {
        this.code = code;
        this.value = value;
    }

    private String code;
    private String value;
}
