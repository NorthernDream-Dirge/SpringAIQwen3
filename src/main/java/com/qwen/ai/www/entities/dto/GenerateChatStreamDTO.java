package com.qwen.ai.www.entities.dto;

/**
 * 类名： CenerateChatStreamDTO
 * 包名： com.qwen.ai.www.entities.dto
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/12
 * 版本号： V1.0
 */
public class GenerateChatStreamDTO {
    private String role;
    private String userMessage;

    public GenerateChatStreamDTO(){

    }

    public GenerateChatStreamDTO(String role, String userMessage) {
        this.role = role;
        this.userMessage = userMessage;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getUserMessage() {
        return userMessage;
    }

    public void setUserMessage(String userMessage) {
        this.userMessage = userMessage;
    }
}
