package com.qwen.ai.www.service;

import com.qwen.ai.www.entities.models.User;
import com.qwen.ai.www.vo.ResultVO;

import java.util.List;

/**
 * 类名： UserService
 * 包名： com.qwen.ai.www.service
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/7
 * 版本号： V1.0
 */

/*
* 接口中的普通方法都是没有方法体的，方法体必须在实现类中去实现，但是私有方法和默认方法可以有方法体
* */
public interface UserService {
    /*
    *查询数据库中的所有数据
    * */
    public abstract List<User> selectAll();

    /*
    * 根据用户ID修改用户信息（修改数据成功几条就返回几）
    * 修改成功时，在前端返回修改成功n条数据
    * */
    String updateById(User user);

    /*
    * 删除功能：根据ID进行删除
    * */
    String deleteById(Integer userId);

    String deleteByIds(Integer userId);

    /*
    * 添加功能
    * */
    ResultVO<Integer> insertUser(User user);
}
