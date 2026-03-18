package com.qwen.ai.www.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qwen.ai.www.entities.models.History;
import org.apache.ibatis.annotations.Mapper;

/**
 * 类名： HistoryMapper
 * 包名： com.qwen.ai.www.mapper
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/13
 * 版本号： V1.0
 */

@Mapper
public interface HistoryMapper extends BaseMapper<History> {
}
