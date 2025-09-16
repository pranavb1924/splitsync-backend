package com.splitsync.authservice.services;

import com.splitsync.authservice.models.User;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.List;

@Service
public interface UserService {
    User register(String firstName, String lastName, String email, String rawPassword);
    Optional<User> findByEmail(String email);
    Optional<User> findById(UUID id);
}
