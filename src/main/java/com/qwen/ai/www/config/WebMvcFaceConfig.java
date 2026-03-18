package com.qwen.ai.www.config;

import com.baidu.aip.face.AipFace;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 类名： WebMvcFaceConfig
 * 包名： com.qwen.ai.www.config
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/8
 * 版本号： V1.0
 */

//配置类，配置为全局变量，注入Spring IOC容器中
@Configuration
public class WebMvcFaceConfig {
    //获取配置文件信息
    //@Value注解是获取配置文件的配置信息
    @Value("${baidu.api.appId}")
    private String appId; //申明配置类的私有变量，用来获取配置类信息
    @Value("${baidu.api.apiKey}")
    private String apiKey;
    @Value("${baidu.api.secretkey}")
    private String secretkey;

    //创建全局连接对象
    @Bean
    public AipFace aipFace() {
        AipFace aipFace = new AipFace(appId, apiKey, secretkey);
        //设置连接参数
        aipFace.setConnectionTimeoutInMillis(3000); //两秒钟延迟，超过两秒就报错
        aipFace.setSocketTimeoutInMillis(10000);//10秒钟网络延迟
        return aipFace;
    }
}
