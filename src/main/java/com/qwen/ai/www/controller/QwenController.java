package com.qwen.ai.www.controller;


import com.qwen.ai.www.entities.dto.ChatDTO;
import com.qwen.ai.www.entities.dto.GenerateChatStreamDTO;
import com.qwen.ai.www.service.QwenService;
import jakarta.annotation.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import reactor.core.publisher.Flux;

import java.awt.*;

/**
 * 类名： QwenController
 * 包名： com.qwen.ai.www.controller
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/11
 * 版本号： V1.0
 */
@Controller
@RequestMapping("/api/qwen")
public class QwenController {

    @Resource
    private QwenService qwenService;

    @GetMapping("/chat") //localhost:8080/api/qwen/chat?message=你好
    @ResponseBody
    public String generateResponse(String message){
        return qwenService.generateResponse(message);
    }

    /*
    * 基础功能
    * message:用户输入问题
    * role:大模型性格角色
    * */
    @ResponseBody
    @RequestMapping("/chat-role")
    public String generateResponse(String role,String message){
        return qwenService.generateResponse(role,message);
    }

    /*
     * 流式输出
     * message:用户问题
     * role：模型角色
     * */
    @ResponseBody
    @RequestMapping(value = "/chat-stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> generateResponseStream(String role, String message){
        return qwenService.generateResponseStream(role, message);
    }

    /*
     * 流式对话
     * message:消息
     * role:角色
     * 将SSE数据转换为JSON
     * 使用DTO传参
     * */
    @ResponseBody
    @RequestMapping(value = "chat-stream-json", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> generateResponseStreamJson(@RequestBody GenerateChatStreamDTO dto){
        return qwenService.generateResponseStreamJson(dto.getRole(),dto.getUserMessage());
    }

    /*
     * 多轮历史对话
     * */
    @ResponseBody
    @RequestMapping("/chatHistory")
    Flux<ServerSentEvent<String>> generateChatResponse(@RequestBody ChatDTO request){
        return qwenService.generateChatResponse(request);
    }
}
