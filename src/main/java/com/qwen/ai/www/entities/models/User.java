package com.qwen.ai.www.entities.models;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * 类名： User
 * 包名： com.qwen.ai.www.entities.model
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/7
 * 版本号： V1.0
 */

@TableName("user_tb") //显示指定数据表的名称 @TableName("表名")
public class User {
    //变量类型：修饰符 数据类型 变量名称v
    //面向对象编程,包装类：就是将基本数据类型转化为一个对象，供前端或接收前端的对象数据(基本：int 包装类：Integer)
    //显示指定数据库主键(@TableId(value = "数据库主键",type = IdType.AUTO)),type=IdType.AUTO
    @TableId(value = "user_id", type = IdType.AUTO)
    private Integer userId;
    private String userName;
    private String userPhone;
    private String userEmail;
    private Integer userStauts;
    private String password;
    public String faceId;
    private String userImage;

    //构造器：创建对象（Java默认提供无参构造器，所以创建对象，但是一旦提供构造器，就会覆盖无参构造器）
    //无参构造器

    public User() {

    }
    //全参构造器
    public User(Integer userId, String userName, String userPhone, String userEmail, Integer userStatus, String password, String faceId, String userImage) {
        this.userId = userId;
        this.userName = userName;
        this.userPhone = userPhone;
        this.userEmail = userEmail;
        this.userStauts = userStatus;
        this.password = password;
        this.faceId = faceId;
        this.userImage = userImage;
    }

    /*
    * private修饰的变量表示封装，封装后的这个变量只能在该类中访问，其他类无法访问
    * 所以需要提供一个方法供其他类来访问(get方法)
    * 其他类修改这个变量时，需要提供一个set方法，才能进行修改数据
    * */

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserPhone() {
        return userPhone;
    }

    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public Integer getUserStatus() {
        return userStauts;
    }

    public void setUserStatus(Integer userStatus) {
        this.userStauts = userStauts;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFaceId() {
        return faceId;
    }

    public void setFaceId(String faceId) {
        this.faceId = faceId;
    }

    public String getUserImage() {
        return userImage;
    }

    public void setUserImage(String userImage) {
        this.userImage = userImage;
    }
}
