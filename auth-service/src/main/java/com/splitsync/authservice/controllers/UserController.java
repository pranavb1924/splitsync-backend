package com.splitsync.authservice.controllers;

import com.splitsync.authservice.dto.UserRequestDTO;
import com.splitsync.authservice.dto.UserResponseDTO;
import com.splitsync.authservice.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(name = "/user")
public class UserController {

    UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody UserRequestDTO userRequestDTO) {
        ;
        return ResponseEntity.ok(this.userService.register(userRequestDTO));
    }
}
