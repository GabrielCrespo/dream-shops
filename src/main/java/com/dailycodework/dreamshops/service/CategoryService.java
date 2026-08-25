package com.dailycodework.dreamshops.service;

import com.dailycodework.dreamshops.dto.CategoryResponse;
import com.dailycodework.dreamshops.exception.ResourceAlreadyExistsException;
import com.dailycodework.dreamshops.exception.ResourceNotFoundException;
import com.dailycodework.dreamshops.model.Category;
import com.dailycodework.dreamshops.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryResponse getById(Long id) {
        return categoryRepository.findById(id)
                .map(Category::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id));
    }

    public CategoryResponse getByName(String name) {
        return categoryRepository.findByName(name)
                .map(Category::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found name " + name));
    }

    public List<CategoryResponse> getAll() {
        return categoryRepository.findAll().stream()
                .map(Category::toResponse)
                .toList();
    }

    public CategoryResponse save(Category category) {
        return Optional.of(category)
                .filter(c -> !categoryRepository.existsByName(c.getName()))
                .map(categoryRepository::save)
                .map(Category::toResponse)
                .orElseThrow(() -> new ResourceAlreadyExistsException(category.getName() + " already exists!"));
    }

    public CategoryResponse update(Category category, Long id) {
        return categoryRepository.findById(id)
                .map(oldCategory -> {
                    oldCategory.setName(category.getName());
                    return categoryRepository.save(oldCategory).toResponse();
                }).orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id));
    }

    public void delete(Long id) {
        categoryRepository.findById(id).ifPresentOrElse(
                categoryRepository::delete,
                () -> {
                    throw new ResourceNotFoundException("Category not found!!");
                }
        );

    }


}
