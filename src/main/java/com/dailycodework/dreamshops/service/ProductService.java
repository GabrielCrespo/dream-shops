package com.dailycodework.dreamshops.service;

import com.dailycodework.dreamshops.dto.*;
import com.dailycodework.dreamshops.exception.ResourceAlreadyExistsException;
import com.dailycodework.dreamshops.exception.ResourceNotFoundException;
import com.dailycodework.dreamshops.model.Category;
import com.dailycodework.dreamshops.model.Image;
import com.dailycodework.dreamshops.model.Product;
import com.dailycodework.dreamshops.repository.CategoryRepository;
import com.dailycodework.dreamshops.repository.ImageRepository;
import com.dailycodework.dreamshops.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    private final CategoryRepository categoryRepository;

    private final ImageRepository imageRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository, ImageRepository imageRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.imageRepository = imageRepository;
    }

    public ProductResponse save(SaveProductRequest request) {

        if (productRepository.existsByNameAndBrand(request.name(), request.brand())) {
            throw new ResourceAlreadyExistsException(request.name() + " " + request.brand() + " already exists!");
        }

        Category category = categoryRepository.findByName(request.category())
                .orElseGet(() -> {
                    Category newCategory = new Category();
                    newCategory.setName(request.category());
                    return categoryRepository.save(newCategory);
                });

        return productRepository.save(request.toProduct(category)).toResponse(null, List.of());
    }

    public ProductResponse getById(Long id) {

        var product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));

        List<ImageResponse> images = imageRepository.findByProductId(product.getId())
                .stream()
                .map(Image::toResponse)
                .toList();

        CategoryResponse categoryResponse = new CategoryResponse(product.getId(), product.getName());

        return product.toResponse(categoryResponse, images);
    }


    public void deleteById(Long id) {
        productRepository.findById(id)
                .ifPresentOrElse(productRepository::delete, () -> {
                    throw new ResourceNotFoundException("Product not found!");
                });
    }

    public ProductResponse update(UpdateProductRequest request, Long id) {

        Category category = categoryRepository.findByName(request.name())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id));

        return productRepository.findById(id)
                .map(product -> request.toProduct(product, category))
                .map(productRepository::save)
                .map(product -> product.toResponse(null, List.of()))
                .orElseThrow(() -> new ResourceNotFoundException("Product not found!"));
    }

    public List<ProductResponse> getAll() {
        return productRepository.findAll().stream()
                .map(product -> {
                    List<ImageResponse> images = imageRepository.findByProductId(product.getId())
                            .stream()
                            .map(Image::toResponse)
                            .toList();

                    CategoryResponse categoryResponse = new CategoryResponse(product.getId(), product.getName());

                    return product.toResponse(categoryResponse, images);

                }).toList();

    }

    public List<ProductResponse> getAllByCategory(String category) {
        return productRepository.findAllByCategoryName(category).stream()
                .map(product -> product.toResponse(null, List.of()))
                .toList();
    }

    public List<ProductResponse> getAllByBrand(String brand) {
        return productRepository.findAllByBrand(brand).stream()
                .map(product -> product.toResponse(null, List.of()))
                .toList();
    }

    public List<ProductResponse> getAllByCategoryAndBrand(String category, String brand) {
        return productRepository.findAllByCategoryNameAndBrand(category, brand).stream()
                .map(product -> product.toResponse(null, List.of()))
                .toList();
    }

    public List<ProductResponse> getAllByName(String name) {
        return productRepository.findAllByName(name).stream()
                .map(product -> product.toResponse(null, List.of()))
                .toList();
    }

    public List<ProductResponse> getAllByBrandAndName(String brand, String name) {
        return productRepository.findAllByBrandAndName(brand, name).stream()
                .map(product -> product.toResponse(null, List.of()))
                .toList();
    }

    public Long countByBrandAndName(String brand, String name) {
        return productRepository.countByBrandAndName(brand, name);
    }


}
