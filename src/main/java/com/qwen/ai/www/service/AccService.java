package com.qwen.ai.www.service;

import com.qwen.ai.www.entities.models.User;
import com.qwen.ai.www.vo.ResultVO;

/**
 * 类名： AccService
 * 包名： com.qwen.ai.www.service
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/8
 * 版本号： V1.0
 */
public interface AccService {

    /*
    * 一般登录：根据手机号码和密码登录，需要返回用户数据
    * */
    ResultVO<User> loginPwd(String userPhone, String password);
    /*
    * 人脸注册
    * */
    ResultVO<Integer> register(String userPhone, String password, String baseImage);
    /*
    * 人脸识别
    * */
    ResultVO<User> faceLogin(String baseImage);
}
