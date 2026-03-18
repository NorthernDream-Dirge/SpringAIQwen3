package com.qwen.ai.www.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qwen.ai.www.entities.models.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 类名： UserMapper
 * 包名： com.qwen.ai.www.mapper
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/7
 * 版本号： V1.0
 */

/*
* 作用：将mapper接口交给Spring的IOC容器管理，作用于启动类注解@MappersScan("com.qwen.ai.www.mapper")一样
* */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    /*
    * BaseMapper<>: 接口中自带删除、添加、查询、修改功能，部署要手写SQL语句
    * */
}