package com.example.demo.controller;

import com.example.demo.domain.AppUser;
import com.example.demo.service.UserService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<AppUser> register(@RequestBody RegisterRequest req){
        return ResponseEntity.ok(userService.register(req.username, req.email, req.password));
    }

    @GetMapping("/me")
    public ResponseEntity<String> me(Authentication auth){
        return ResponseEntity.ok(auth.getName());
    }

    @Data
    public static class RegisterRequest {public String username; public String email; public String password;}
}
