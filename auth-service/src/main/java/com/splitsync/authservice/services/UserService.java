package com.splitsync.authservice.services;

import com.splitsync.authservice.dto.UserRequestDTO;
import com.splitsync.authservice.dto.UserResponseDTO;
import com.splitsync.authservice.models.User;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.List;

@Service
public interface UserService {
    UserResponseDTO register(UserRequestDTO userRequestDTO);
    Optional<User> findByEmail(String email);
    Optional<User> findById(UUID id);
}
