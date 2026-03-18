package com.qwen.ai.www.service;

import com.qwen.ai.www.entities.models.History;
import com.qwen.ai.www.vo.ResultVO;

import java.util.List;
import java.util.Map;

/**
 * 类名： HistoryService
 * 包名： com.qwen.ai.www.service
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/13
 * 版本号： V1.0
 */
public interface HistoryService {
    /*
    * 将对话内容存储到数据库
    * */
    ResultVO<Integer> saveToMySQL(History history);

    /*
    * 根据sessionId获取值（存入一个集合中，一个对话框分别存入一个集合）
    * */
    ResultVO<List<Map<String,Object>>> switchHistory(Integer sessionId);

    /*
    * 根据登录用户查询用户历史消息
    * */
    ResultVO<List<History>> getHistory(String username);
}
