package com.dailycodework.dreamshops.dto;

import com.dailycodework.dreamshops.model.User;

public record UpdateUserRequest(String firstname, String lastname) {

    public User toEntity() {
        User user = new User();
        user.setFirstName(this.firstname());
        user.setLastName(this.lastname());
        return user;
    }
}
