package com.example.demo.repository;

import com.example.demo.domain.Product;
import com.example.demo.domain.Gender;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByGender(Gender gender);
}
