package com.dailycodework.dreamshops.dto;

import java.math.BigDecimal;

public record OrderItemResponse(Long productId, Long productName, Integer quantity, BigDecimal price) {
}
