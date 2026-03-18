package com.qwen.ai.www.vo;

/**
 * 类名： RresultVO
 * 包名： com.qwen.ai.www.vo
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/8
 * 版本号： V1.0
 */
public class ResultVO<T> {
    /*
    * 比如：登录成功巩固
    * code:200, msg:"正在登录", data:User
    *
    * 登录失败
    * code:400, msg:"密码输入错误", data: null
    * */
    private Integer code; //200 400 600 no usages
    private String msg; //密码错误，账户未注册
    private T data;

    //提供构造器用来实现返回值(成功：全参构造器)
    public ResultVO(Integer code, String msg, T data) {
        this.code = code; //200
        this.msg = msg; //正在登录
        this.data = data; //User
    }

    //失败时返回值(code,msg)
    public ResultVO(Integer code, String msg) {
        this.code = code; //200
        this.msg = msg;  //正在登录
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
