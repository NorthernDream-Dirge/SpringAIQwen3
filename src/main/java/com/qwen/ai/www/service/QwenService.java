package com.qwen.ai.www.service;

import com.qwen.ai.www.entities.dto.ChatDTO;
import org.springframework.http.codec.ServerSentEvent;
import reactor.core.publisher.Flux;

/**
 * 类名： QwenService
 * 包名： com.qwen.ai.www.service
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/11
 * 版本号： V1.0
 */
public interface QwenService {
    /*
     * 基础对话功能
     * message:对话问题
     * */
    String generateResponse(String message);

    /*
    * 设置大模型角色（）
    * */
    String generateResponse(String role, String message);

    /*
    * 流式输出
    * message:用户问题
    * role：模型角色
    * */
    Flux<String> generateResponseStream(String role, String message);

    /*
    * 流式对话
    * message:消息
    * role:角色
    * 将SSE数据转换为JSON
    * */
    Flux<ServerSentEvent<String>> generateResponseStreamJson(String role, String userMessage);

    /*
    * 多轮历史对话
    * */
    Flux<ServerSentEvent<String>> generateChatResponse(ChatDTO request);
}
