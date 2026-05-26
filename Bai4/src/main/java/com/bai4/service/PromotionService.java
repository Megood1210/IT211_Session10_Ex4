package com.bai4.service;

import com.bai4.dto.ApplyPromotionRequest;
import com.bai4.dto.PromotionRequest;
import com.bai4.entity.Order;
import com.bai4.entity.Promotion;
import com.bai4.exception.BusinessException;
import com.bai4.repository.OrderRepository;
import com.bai4.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class PromotionService {
    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    public Promotion createPromotion(PromotionRequest request) {
        Promotion promotion = new Promotion();

        promotion.setCode(request.getCode());
        promotion.setDiscountPercent(request.getDiscountPercent());
        promotion.setIsActive(request.getIsActive());

        Promotion saved = promotionRepository.save(promotion);

        log.info("Tạo promotion thành công: {}", saved.getCode());

        return saved;
    }

    public Order applyPromotion(ApplyPromotionRequest request) {
        String promoCode = request.getPromoCode();

        if ("EXPIRED".equalsIgnoreCase(promoCode)) {
            throw new BusinessException("Mã giảm giá đã hết hạn");
        }

        if ("CRASH".equalsIgnoreCase(promoCode)) {
            throw new NullPointerException("Giả lập lỗi hệ thống");
        }

        Promotion promotion = promotionRepository.findByCode(promoCode).orElseThrow(() -> new BusinessException("Mã giảm giá không tồn tại"));

        if (!promotion.getIsActive()) {
            throw new BusinessException("Mã giảm giá đã bị vô hiệu hóa");
        }

        Order order = orderRepository.findById(request.getOrderId()).orElseThrow(() -> new BusinessException("Không tìm thấy đơn hàng"));

        double discountAmount = order.getTotalAmount() * promotion.getDiscountPercent() / 100.0;

        double finalAmount = order.getTotalAmount() - discountAmount;

        order.setDiscountAmount(discountAmount);

        order.setFinalAmount(finalAmount);

        Order updated = orderRepository.save(order);

        log.info("Áp dụng promo {} thành công cho order {}", promoCode, order.getId());

        return updated;
    }
}