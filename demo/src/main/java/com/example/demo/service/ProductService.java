package com.example.demo.service;

import com.example.demo.domain.*;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.ProductVariantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductVariantRepository variantRepository;

    public Product createProduct(Long categoryId, String name, String description, String brand, Gender gender){
        Category cat = categoryRepository.findById(categoryId).orElseThrow();
        Product p = Product.builder()
                .category(cat)
                .name(name)
                .description(description)
                .brand(brand)
                .gender(gender)
                .build();
        return productRepository.save(p);
    }

    public ProductVariant addVariant(Long productId, BottleSize size, BigDecimal price, Integer stock, String sku){
        Product product = productRepository.findById(productId).orElseThrow();
        ProductVariant variant = ProductVariant.builder()
                .product(product)
                .size(size)
                .price(price)
                .stock(stock)
                .sku(sku)
                .build();
        return variantRepository.save(variant);
    }

    public List<Product> all(){return productRepository.findAll();}
    public Optional<Product> byId(Long id){return productRepository.findById(id);}
    public List<Product> byGender(Gender g){return productRepository.findByGender(g);}
}
