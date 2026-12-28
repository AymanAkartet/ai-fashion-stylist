
package com.ayman.aifashionstylist.dto;

import java.math.BigDecimal;

public class ProfileResponse {

    private Long id;
    private Integer age;
    private BigDecimal heightCm;
    private BigDecimal weightKg;
    private String gender;
    private Long userId;

    public ProfileResponse() {
    }

    public ProfileResponse(
            Long id,
            Integer age,
            BigDecimal heightCm,
            BigDecimal weightKg,
            String gender,
            Long userId) {

        this.id = id;
        this.age = age;
        this.heightCm = heightCm;
        this.weightKg = weightKg;
        this.gender = gender;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public BigDecimal getHeightCm() {
        return heightCm;
    }

    public void setHeightCm(BigDecimal heightCm) {
        this.heightCm = heightCm;
    }

    public BigDecimal getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(BigDecimal weightKg) {
        this.weightKg = weightKg;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
