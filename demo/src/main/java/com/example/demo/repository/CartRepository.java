package com.example.demo.repository;

import com.example.demo.domain.Cart;
import com.example.demo.domain.CartStatus;
import com.example.demo.domain.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findFirstByUserAndStatusOrderByIdDesc(AppUser user, CartStatus status);
}
