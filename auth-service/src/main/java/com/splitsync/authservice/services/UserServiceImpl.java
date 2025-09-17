package com.splitsync.authservice.services;

import com.splitsync.authservice.dto.UserRequestDTO;
import com.splitsync.authservice.dto.UserResponseDTO;
import com.splitsync.authservice.mapper.UserMapper;
import com.splitsync.authservice.models.User;
import com.splitsync.authservice.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponseDTO register(UserRequestDTO userRequestDTO) {
        User user = new User();
        user = UserMapper.toEntity(userRequestDTO);
        this.userRepository.save(user);
        return UserMapper.toResponse(user);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return this.userRepository.findByEmail(email);
    }

    @Override
    public Optional<User> findById(UUID id) {
        return Optional.empty();
    }
}
