package com.example.demo.service;

import com.example.demo.domain.AppUser;
import com.example.demo.domain.UserRole;
import com.example.demo.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AppUser register(String username, String email, String rawPassword){
        AppUser user = AppUser.builder()
                .username(username)
                .email(email)
                .passwordHash(passwordEncoder.encode(rawPassword))
                .role(UserRole.CUSTOMER)
                .build();
        return userRepository.save(user);
    }

    public Optional<AppUser> findByUsername(String username){return userRepository.findByUsername(username);}
}
