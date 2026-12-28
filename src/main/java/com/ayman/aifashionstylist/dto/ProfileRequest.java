
package com.ayman.aifashionstylist.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class ProfileRequest {

    @Min(value = 13, message = "Age must be at least 13.")
    @Max(value = 120, message = "Age must not exceed 120.")
    private Integer age;

    @DecimalMin(value = "0.00", inclusive = false,
            message = "Height must be greater than zero.")
    @DecimalMax(value = "300.00",
            message = "Height must not exceed 300 cm.")
    private BigDecimal heightCm;

    @DecimalMin(value = "0.00", inclusive = false,
            message = "Weight must be greater than zero.")
    @DecimalMax(value = "500.00",
            message = "Weight must not exceed 500 kg.")
    private BigDecimal weightKg;

    @Size(max = 30, message = "Gender must not exceed 30 characters.")
    private String gender;

    public ProfileRequest() {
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
}
