package com.dailycodework.dreamshops.controller;

import com.dailycodework.dreamshops.dto.ApiResponse;
import com.dailycodework.dreamshops.dto.SaveProductRequest;
import com.dailycodework.dreamshops.dto.UpdateProductRequest;
import com.dailycodework.dreamshops.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping("${api.prefix}/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAll() {
        return ResponseEntity.ok(new ApiResponse("All products success!!", productService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse("success", productService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> save(@RequestBody SaveProductRequest request) {
        return ResponseEntity.status(CREATED).body(new ApiResponse("Save success", productService.save(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> update(@RequestBody UpdateProductRequest request, @PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse("Update success", productService.update(request, id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        productService.deleteById(id);
        return ResponseEntity.ok(new ApiResponse("Delete success", id));
    }

    @GetMapping("/brand-and-name")
    public ResponseEntity<ApiResponse> getByBrandAndName(@RequestParam String brand, @RequestParam String name) {
        return ResponseEntity.ok(new ApiResponse("Success by name and brand", productService.getAllByBrandAndName(brand, name)));
    }

    @GetMapping("/category/{category}/brand/{brand}")
    public ResponseEntity<ApiResponse> getByCategoryAndBrand(@PathVariable String category, @PathVariable String brand) {
        return ResponseEntity.ok(new ApiResponse("Success by category and brand", productService.getAllByCategoryAndBrand(category, brand)));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse> getAllByName(@PathVariable String name) {
        return ResponseEntity.ok(new ApiResponse("Success all by name", productService.getAllByName(name)));
    }

    @GetMapping("/brand/{brand}")
    public ResponseEntity<ApiResponse> getAllByBrand(@PathVariable String brand) {
        return ResponseEntity.ok(new ApiResponse("Success all by brand", productService.getAllByBrand(brand)));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse> getAllByCategory(@PathVariable String category) {
        return ResponseEntity.ok(new ApiResponse("Success all by category", productService.getAllByCategory(category)));
    }

    @GetMapping("count/brand-and-name")
    public ResponseEntity<ApiResponse> countByBrandAndName(@RequestParam String brand, @RequestParam String name) {
        return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("No products found!", productService.countByBrandAndName(brand, name)));
    }
}
