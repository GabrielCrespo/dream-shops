package com.dailycodework.dreamshops.service;

import com.dailycodework.dreamshops.dto.CreateUserRequest;
import com.dailycodework.dreamshops.dto.UpdateUserRequest;
import com.dailycodework.dreamshops.dto.UserResponse;
import com.dailycodework.dreamshops.exception.ResourceAlreadyExistsException;
import com.dailycodework.dreamshops.exception.ResourceNotFoundException;
import com.dailycodework.dreamshops.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final ModelMapper mapper;

    public UserService(UserRepository userRepository, ModelMapper mapper) {
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    public UserResponse getById(Long id) {
        return userRepository.findById(id)
                .map(user -> mapper.map(user, UserResponse.class))
                .orElseThrow(() -> new ResourceNotFoundException("User not found!!"));
    }

    public UserResponse create(CreateUserRequest request) {
        return Optional.of(request)
                .filter(req -> !userRepository.existsByEmail(req.email()))
                .map(req -> userRepository.save(req.toEntity()))
                .map(user -> mapper.map(user, UserResponse.class))
                .orElseThrow(() -> new ResourceAlreadyExistsException("Email already exists"));
    }

    public UserResponse update(Long id, UpdateUserRequest request) {
        return userRepository.findById(id)
                .map(req -> userRepository.save(request.toEntity()))
                .map(user -> mapper.map(user, UserResponse.class))
                .orElseThrow(() -> new ResourceNotFoundException("User not found!!"));
    }

    public void deleteById(Long id) {
        userRepository.findById(id).ifPresentOrElse(userRepository::delete, () -> {
            throw new ResourceNotFoundException("User not found!!");
        });
    }
}
