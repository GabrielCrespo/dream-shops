package com.dailycodework.dreamshops.dto;

import java.math.BigDecimal;

public record CartItemResponse(Long id, Integer quantity, BigDecimal unityPrice, ProductResponse product) {
}
