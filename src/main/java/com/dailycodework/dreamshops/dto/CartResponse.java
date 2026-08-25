package com.dailycodework.dreamshops.dto;

import com.dailycodework.dreamshops.model.CartItem;

import java.math.BigDecimal;
import java.util.Set;

public record CartResponse(Long id, Set<CartItemResponse> cartItens, BigDecimal totalAmount) {
}
