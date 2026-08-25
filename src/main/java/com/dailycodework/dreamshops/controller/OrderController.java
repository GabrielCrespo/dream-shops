package com.dailycodework.dreamshops.controller;

import com.dailycodework.dreamshops.dto.ApiResponse;
import com.dailycodework.dreamshops.exception.ResourceNotFoundException;
import com.dailycodework.dreamshops.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${api.prefix}/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse> getById(@PathVariable Long userId) {
        try {
            return ResponseEntity.ok(new ApiResponse("Order Succesfully found!", orderService.getById(userId)));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(e.getMessage(), null));
        }
    }

    @PostMapping("/{userId}")
    public ResponseEntity<ApiResponse> create(@PathVariable Long userId) {
        try {
            return ResponseEntity.ok(new ApiResponse("Order Succesfully created!", orderService.place(userId)));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(e.getMessage(), null));
        }
    }
}
