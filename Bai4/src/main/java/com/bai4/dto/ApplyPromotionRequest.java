package com.bai4.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ApplyPromotionRequest {
    @NotNull(message = "orderId không được để trống")
    private Long orderId;

    @NotBlank(message = "promoCode không được để trống")
    private String promoCode;
}