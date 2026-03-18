package com.qwen.ai.www;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
* Spring Boot程序员的入口（启动类）
* 使用SpringBootApplication标注的类，就是启动类
* */
@SpringBootApplication
public class SpringAiQwen3Application {

    public static void main(String[] args) {
        /*通过Spring的框架的IOC容器运行（自动装配）*/
        SpringApplication.run(SpringAiQwen3Application.class, args);

    }

}
