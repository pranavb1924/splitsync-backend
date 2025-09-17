package com.splitsync.authservice.mapper;

import com.splitsync.authservice.dto.UserRequestDTO;
import com.splitsync.authservice.dto.UserResponseDTO;
import com.splitsync.authservice.models.User;

public final class UserMapper {
    private UserMapper() {}

    public static User toEntity(UserRequestDTO dto) {
        if (dto == null) return null;
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        return user;
    }

    public static UserResponseDTO toResponse(User u) {
        if (u == null) return null;
        return new UserResponseDTO(
                u.getUserId().toString(),
                u.getFirstName(),
                u.getLastName(),
                u.getEmail()
        );
    }
}
