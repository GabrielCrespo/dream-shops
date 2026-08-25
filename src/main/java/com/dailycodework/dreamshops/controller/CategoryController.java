package com.dailycodework.dreamshops.controller;

import com.dailycodework.dreamshops.dto.ApiResponse;
import com.dailycodework.dreamshops.model.Category;
import com.dailycodework.dreamshops.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${api.prefix}/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAll() {
        return ResponseEntity.ok(new ApiResponse("Found all", categoryService.getAll()));
    }

    @GetMapping("category/{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse("Found by id", categoryService.getById(id)));
    }

    @GetMapping("category/name/{name}")
    public ResponseEntity<ApiResponse> getByName(@PathVariable String name) {
        return ResponseEntity.ok(new ApiResponse("Found by name", categoryService.getByName(name)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> save(@RequestBody Category category) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("Created", categoryService.save(category)));
    }

    @PutMapping("category/{id}")
    public ResponseEntity<ApiResponse> update(@RequestBody Category category, @PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse("Updated", categoryService.update(category, id)));
    }

    @DeleteMapping("category/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(new ApiResponse("Deleted", null));
    }
}
