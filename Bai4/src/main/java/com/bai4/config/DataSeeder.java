package com.bai4.config;

import com.bai4.entity.Order;
import com.bai4.entity.Promotion;
import com.bai4.repository.OrderRepository;
import com.bai4.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final PromotionRepository promotionRepository;

    private final OrderRepository orderRepository;

    @Override
    public void run(String... args) {
        if (promotionRepository.count() == 0) {
            promotionRepository.save(new Promotion(null, "VIP10", 10, true));

            promotionRepository.save(new Promotion(null, "DISABLED", 20, false));
        }

        if (orderRepository.count() == 0) {
            Order order = new Order();

            order.setTotalAmount(1_000_000.0);

            order.setDiscountAmount(0.0);

            order.setFinalAmount(1_000_000.0);

            orderRepository.save(order);
        }
    }
}