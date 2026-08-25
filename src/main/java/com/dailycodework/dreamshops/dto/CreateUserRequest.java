package com.dailycodework.dreamshops.dto;

import com.dailycodework.dreamshops.model.User;

public record CreateUserRequest(String firstname, String lastname, String email, String password) {

    public User toEntity() {
        User user = new User();
        user.setFirstName(this.firstname());
        user.setLastName(this.lastname());
        user.setEmail(this.email());
        user.setPassword(this.password());
        return user;
    }

}
