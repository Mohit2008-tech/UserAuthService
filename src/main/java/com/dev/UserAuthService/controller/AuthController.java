package com.dev.UserAuthService.controller;

import com.dev.UserAuthService.dto.AuthRequest;
import com.dev.UserAuthService.dto.LoginResponse;
import com.dev.UserAuthService.dto.UserDto;
import com.dev.UserAuthService.model.User;
import com.dev.UserAuthService.service.AuthService;
import com.dev.UserAuthService.service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signUp(@Valid @RequestBody AuthRequest authRequest) {
        // Implement the logic for user sign-up
        User user = authService.signUp(authRequest.getEmail(), authRequest.getPassword());
        if(user == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(from(user));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody AuthRequest authRequest) {
        // Implement the logic for user login
        String token = authService.login(authRequest.getEmail(), authRequest.getPassword());
        if(token == null) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(token);
        return ResponseEntity.ok(loginResponse);
    }

    @GetMapping("/validate")
    public ResponseEntity<UserDto> validateToken(@RequestHeader("Authorization") String token) {
        // Implement the logic to validate the token

        System.out.println("Token received for validation: " + token);
        if(!token.startsWith("Bearer ")) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        try{
            // Validate the token using JwtService
            Claims claims = jwtService.parseToken(token.substring("Bearer ".length()));
            UserDto userDto = new UserDto();
            userDto.setEmail(claims.getSubject());
            userDto.setRole(claims.get("role", String.class));
            return ResponseEntity.ok(userDto);
        }
        catch (JwtException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    UserDto from(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setEmail(user.getEmail());
        userDto.setRole(user.getRole().name());
        return userDto;
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("UserAuthService is running.");
    }
}
