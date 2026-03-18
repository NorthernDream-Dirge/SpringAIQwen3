package com.qwen.ai.www.controller;

import com.qwen.ai.www.entities.models.User;
import com.qwen.ai.www.service.UserService;
import com.qwen.ai.www.vo.ResultVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 类名： UserController
 * 包名： com.qwen.ai.www.controller
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/7
 * 版本号： V1.0
 */

@Controller//将这个类标注为一个控制器类，用来与前端用户进行‘数据交互’ 或者 ‘视图（前端代码）转发’
@RequestMapping("/api/user") //表示访问接口
public class UserController {

    @Resource
    private UserService userService;


    @RequestMapping("/selectAll") //运行Spring Boot程序，浏览器访问localhost:8080/api/user/selectAll
    @ResponseBody //注释的作用：将维护数据以JSON格式发送给前端（数据交互），当不使用这个注解时，默认做视图转发
    public List<User> selectAll(){
        List<User> users = userService.selectAll();
        return users;
    }

    /*
    * 修改：根据用户ID进行修改
    * */
    @ResponseBody
    @RequestMapping("/updateById")
    public String updateById(User user){
        String str = userService.updateById(user);
        return str;
    }

    /*
    * 根据用户ID进行删除
    * */
    @ResponseBody
    @RequestMapping("/deleteById") //localhost:8080/api/user/deleteById?userId=3
    public String deleteById(Integer userId){
        return userService.deleteById(userId);
    }

    @ResponseBody
    @RequestMapping("/deleteByIds") //localhost:8080/api/user/deleteByIds?userId=3
    public String deleteByIds(Integer userId){
        return  userService.deleteByIds(userId);
    }

    /*
    * 添加功能
    * */
    @ResponseBody
    @RequestMapping("/insertUser") //localhost:8080/api/user/insertUser?userName=韩老魔&password=123456
    public ResultVO<Integer> insert(User user){
        return userService.insertUser(user);
    }
}
