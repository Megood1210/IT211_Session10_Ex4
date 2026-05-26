package com.bai4.controller;

import com.bai4.dto.ApplyPromotionRequest;
import com.bai4.dto.PromotionRequest;
import com.bai4.entity.Order;
import com.bai4.entity.Promotion;
import com.bai4.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {
    private final PromotionService promotionService;

    @PostMapping
    public Promotion createPromotion(@Valid @RequestBody PromotionRequest request) {
        return promotionService.createPromotion(request);
    }

    @PostMapping("/apply")
    public Order applyPromotion(@Valid @RequestBody ApplyPromotionRequest request) {
        return promotionService.applyPromotion(request);
    }
}