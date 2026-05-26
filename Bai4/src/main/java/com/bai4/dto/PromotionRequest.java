package com.bai4.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PromotionRequest {
    @NotBlank(message = "Code không được để trống")
    private String code;

    @Min(value = 1, message = "discountPercent phải từ 1 đến 100")
    @Max(value = 100, message = "discountPercent phải từ 1 đến 100")
    private Integer discountPercent;

    private Boolean isActive;
}