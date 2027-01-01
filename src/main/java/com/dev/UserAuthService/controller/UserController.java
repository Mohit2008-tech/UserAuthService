package com.dev.UserAuthService.controller;

import com.dev.UserAuthService.dto.UserDto;
import com.dev.UserAuthService.model.User;
import com.dev.UserAuthService.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RequestMapping("/users")
@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @GetMapping("/me")
    public ResponseEntity<UserDto> me(Authentication authentication){
            Optional<User> userOptional = userRepository.findByEmail(authentication.getName());
            if(userOptional.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
        UserDto userDto = new UserDto();
        userDto.setId(userOptional.get().getId());
        userDto.setEmail(userOptional.get().getEmail());
        userDto.setRole(userOptional.get().getRole().name());
        return ResponseEntity.ok(userDto);
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("UserAuthService is running.");
    }
}
