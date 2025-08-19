package com.example.forum.controller;

import com.example.forum.domain.User;
import com.example.forum.dto.AuthDtos;
import com.example.forum.security.JwtUtil;
import com.example.forum.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final UserService userService;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authManager, UserService userService, JwtUtil jwtUtil) {
        this.authManager = authManager;
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthDtos.AuthResponse> register(@Valid @RequestBody AuthDtos.RegisterRequest req) {
        User u = userService.register(req.name, req.email, req.password);
        String token = jwtUtil.generateToken(u.getEmail(), Map.of("uid", u.getId(), "name", u.getName()));
        return ResponseEntity.ok(new AuthDtos.AuthResponse(token));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthDtos.AuthResponse> login(@Valid @RequestBody AuthDtos.LoginRequest req) {
        Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email, req.password));
        String token = jwtUtil.generateToken(auth.getName(), Map.of());
        return ResponseEntity.ok(new AuthDtos.AuthResponse(token));
    }
}
