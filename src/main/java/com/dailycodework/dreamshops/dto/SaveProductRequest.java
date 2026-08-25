package com.dailycodework.dreamshops.dto;

import com.dailycodework.dreamshops.model.Category;
import com.dailycodework.dreamshops.model.Product;

import java.math.BigDecimal;

public record SaveProductRequest(String name,
                                 String brand,
                                 BigDecimal price,
                                 Integer inventory,
                                 String description,
                                 String category) {

    public Product toProduct(Category category) {
        Product product = new Product();
        product.setName(name);
        product.setBrand(brand);
        product.setPrice(price);
        product.setInventory(inventory);
        product.setDescription(description);
        product.setCategory(category);
        return product;
    }
}
