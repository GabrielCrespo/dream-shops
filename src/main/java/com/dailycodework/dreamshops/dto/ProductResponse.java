package com.dailycodework.dreamshops.dto;

import java.math.BigDecimal;
import java.util.List;

public record ProductResponse(Long id,
                              String name,
                              String brand,
                              BigDecimal price,
                              Integer inventory,
                              String description,
                              CategoryResponse category,
                              List<ImageResponse> images) {

}