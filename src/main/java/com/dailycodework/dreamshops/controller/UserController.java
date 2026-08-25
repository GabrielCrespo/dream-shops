package com.dailycodework.dreamshops.controller;

import com.dailycodework.dreamshops.dto.ApiResponse;
import com.dailycodework.dreamshops.dto.CreateUserRequest;
import com.dailycodework.dreamshops.dto.UpdateUserRequest;
import com.dailycodework.dreamshops.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${api.prefix}/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse("User found", userService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> create(@RequestBody CreateUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse("User created!", userService.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> update(@RequestBody UpdateUserRequest request, @PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse("User updated!", userService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        userService.deleteById(id);
        return ResponseEntity.ok(new ApiResponse("User deleted!", null));
    }


}
