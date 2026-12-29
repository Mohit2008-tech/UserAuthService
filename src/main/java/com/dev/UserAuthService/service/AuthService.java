package com.dev.UserAuthService.service;

import com.dev.UserAuthService.dto.AuthRequest;
import com.dev.UserAuthService.model.Role;
import com.dev.UserAuthService.model.User;
import com.dev.UserAuthService.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    public User signUp(String email, String password) {
        // Implement sign-up logic here
            if(userRepository.existsByEmail(email)) {
            return null;
        }

        User user = new User();
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setRole(Role.USER);

        return userRepository.save(user);
    }

    public String login(String email, String password) {
        // Implement login logic here
        Optional<User> userOptional = userRepository.findByEmail(email);
        if (userOptional.isEmpty() || !passwordEncoder.matches(password, userOptional.get().getPasswordHash()))  {
           return null;
        }
        return jwtService.generateToken(userOptional.get());
    }
}
