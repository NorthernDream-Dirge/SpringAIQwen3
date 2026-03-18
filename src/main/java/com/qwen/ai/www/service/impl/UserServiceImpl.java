package com.qwen.ai.www.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qwen.ai.www.entities.models.User;
import com.qwen.ai.www.mapper.UserMapper;
import com.qwen.ai.www.service.UserService;
import com.qwen.ai.www.vo.ResultVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import javax.xml.transform.Result;
import java.util.List;

@Service //@Mapper注解作用相同，名字不一样而已（将类交给Spring IOC容器管理）
public class UserServiceImpl implements UserService {

    /*
     * Java类实现接口时，需要实现接口中的所有普通方法
     * 查询数据库所有数据
     * */

    //UserMapper userMapper = new UserMapper();
    //注入接口实现对应的实体类对象（IOC容器中进行注入）
    @Resource
    private UserMapper userMapper; //相当于上面的创建对象这个过程

    public List<User> selectAll(){
        //相当于执行:    select * from user_tb
        List<User> users = userMapper.selectList(null);
        if (users.size() >= 0){
            return users;
        }else{
            return null;
        }
    }

    /*
     * 根据用户ID修改用户信息（修改数据成功几条就返回几（5条数据--->5    修改失败---->0 ））
     * 修改成功时，在前端返回《修改成功n条数据》
     * */
    public String updateById(User user){
        //条件构造器（是一个对象）(update user_tb set(user_name = UserName) where user_id = userId
        LambdaQueryWrapper<User> queryWrapper = null;
        queryWrapper = new LambdaQueryWrapper<>(); //where 条件
        // 1 .eq：等同于SQL语句中的 =
        //2. User::getUserId：等同于 user_id，现在 where user_id =
        queryWrapper.eq(User::getUserId, user.getUserId());  // where user_id = user.getUserId

        //调用mapper层接口
        int i = userMapper.update(user, queryWrapper);
        if (i > 0)
            return "成功修改"+i+"条数据";
        return "修改数据失败！";
    }
    /*
     *
     * 根据用户Id进行删除(ctrl + i快速实现接口方法)
     * */
    @Override
    public String deleteById(Integer userId) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUserId,userId);  // where user_id = userId
        int i = userMapper.delete(queryWrapper);
        if (i > 0)
            return "成功删除"+i+"数据";
        return "删除失败！";
    }
    /*
     * 使用方法userMapper.updateById(user), userMapper.deleteById(user/Id)
     * 需要显示指定数据库字段的主键，在实体类中指定：type = IdType.AUTO
     *     @TableId(value = "user_id", type=IdType.AUTO)
     *     private Integer userId;
     * */
    @Override
    public String deleteByIds(Integer userId) {
        int result = userMapper.deleteById(userId);
        if (result > 0)
            return "删除数据成功！";
        return "删除数据失败！";

    }
    /*
     * 添加功能
     * */
    @Override
    public ResultVO<Integer> insertUser(User user) {

        int i = userMapper.insert(user);
        if (i > 0)
            return new ResultVO<>(200, "数据添加成功！", i);
        return new ResultVO<>(400, "数据添加失败！");
    }
}
