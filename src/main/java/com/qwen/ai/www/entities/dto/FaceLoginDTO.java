package com.qwen.ai.www.entities.dto;

/**
 * 类名： FaceLoginDTO
 * 包名： com.qwen.ai.www.entities.dto
 * 描述：
 * 作者：Avocado
 * 创建日期： 2026/3/11
 * 版本号： V1.0
 */
public class FaceLoginDTO {
    private String baseImage;

    public FaceLoginDTO() {

    }

    public FaceLoginDTO(String baseImage) {
        this.baseImage = baseImage;
    }

    public String getBaseImage() {
        return baseImage;
    }
    public void setBaseImage(String baseImage) {
        this.baseImage = baseImage;
    }
}
