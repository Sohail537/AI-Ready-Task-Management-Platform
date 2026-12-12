
package com.taskmanager.mapper;

import com.taskmanager.dto.request.UserRequestDto;
import com.taskmanager.dto.response.UserResponseDto;
import com.taskmanager.entity.User;

public class UserMapper {

    private UserMapper() {
    }

    public static User toEntity(UserRequestDto request) {

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        return user;
    }

    public static UserResponseDto toResponseDto(User user) {

        UserResponseDto response = new UserResponseDto();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return response;
    }
}