package com.dev.UserAuthService.service;

import com.dev.UserAuthService.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey key;
    private final long expirySeconds;

    public JwtService(@Value("${jwt.secret-key}") String secretKey, @Value("${jwt.expiration}") long expirySeconds) {
        this.key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        this.expirySeconds = expirySeconds;
    }

    public Claims parseToken(String token){

        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    
    public String generateToken(User user) {
        // Implement JWT token generation logic here
        return Jwts.builder()
                .subject(user.getEmail())
                .issuedAt(new Date())
                .issuer("UserAuthService")
                .expiration(new Date(System.currentTimeMillis() + expirySeconds * 1000))
                .claim("role", user.getRole().name())
                .signWith(key)
                .compact();
    }
}
