package com.dailycodework.dreamshops.dto;

import com.dailycodework.dreamshops.model.Category;
import com.dailycodework.dreamshops.model.Product;

import java.math.BigDecimal;
import java.util.Optional;

public record UpdateProductRequest(String name,
                                   String brand,
                                   BigDecimal price,
                                   Integer invetory,
                                   String description) {

    public Product toProduct(Product product, Category category) {
        product.setName(Optional.ofNullable(name).orElse(product.getName()));
        product.setBrand(Optional.ofNullable(brand).orElse(product.getBrand()));
        product.setPrice(Optional.ofNullable(price).orElse(product.getPrice()));
        product.setInventory(Optional.ofNullable(invetory).orElse(product.getInventory()));
        product.setDescription(Optional.ofNullable(description).orElse(product.getDescription()));
        product.setCategory(Optional.ofNullable(category).orElse(product.getCategory()));
        return product;
    }
}
