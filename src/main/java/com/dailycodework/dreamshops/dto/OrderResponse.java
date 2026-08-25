package com.dailycodework.dreamshops.dto;

import com.dailycodework.dreamshops.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(Long id,
                            Long userId,
                            LocalDateTime orderDate,
                            BigDecimal totalAmount,
                            OrderStatus status,
                            List<OrderItemResponse> orderItems) {
}
