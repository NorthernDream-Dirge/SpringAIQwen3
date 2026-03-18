package com.qwen.ai.www.controller;

import com.qwen.ai.www.entities.models.History;
import com.qwen.ai.www.service.HistoryService;
import com.qwen.ai.www.vo.ResultVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;

/**
 * 类名： HistoryController
 * 包名： com.qwen.ai.www.controller
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/13
 * 版本号： V1.0
 */
@Controller
@RequestMapping("/api/history")
public class HistoryController {

    @Resource
    private HistoryService historyService;

    /*存储到数据库*/
    @ResponseBody
    @RequestMapping("/saveToMySQL")
    public ResultVO<Integer> saveToMySQL(@RequestBody History history){
        return historyService.saveToMySQL(history);
    }

    /*
     * 根据sessionId获取值（存入一个集合中，一个对话框分别存入一个集合）
     * */
    @ResponseBody
    @RequestMapping("/switchHistory")
    public ResultVO<List<Map<String, Object>>> switchHistory(Integer sessionId){
        return historyService.switchHistory(sessionId);
    }
    /*
     * 根据登录用户查询用户历史消息
     * */
    @ResponseBody
    @RequestMapping("/getHistory")
    ResultVO<List<History>> getHistory(String username){
        return historyService.getHistory(username);
    }

}
