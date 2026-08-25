package com.dailycodework.dreamshops.dto;

import java.util.List;

public record UserResponse(Long id, String firstname, String lastname, String email, CartResponse cart,
                           List<OrderResponse> orders) {
}
