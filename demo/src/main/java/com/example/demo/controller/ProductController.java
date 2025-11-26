package com.example.demo.controller;

import com.example.demo.domain.*;
import com.example.demo.service.ProductService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public List<Product> all(){return productService.all();}

    @GetMapping("/{id}")
    public ResponseEntity<Product> byId(@PathVariable Long id){
        return productService.byId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/gender/{gender}")
    public List<Product> byGender(@PathVariable Gender gender){return productService.byGender(gender);}

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody CreateProductRequest req){
        Product p = productService.createProduct(req.categoryId, req.name, req.description, req.brand, req.gender);
        return ResponseEntity.ok(p);
    }

    @PostMapping("/{id}/variants")
    public ResponseEntity<ProductVariant> addVariant(@PathVariable Long id, @RequestBody AddVariantRequest req){
        ProductVariant v = productService.addVariant(id, req.size, req.price, req.stock, req.sku);
        return ResponseEntity.ok(v);
    }

    @Data
    public static class CreateProductRequest {
        public Long categoryId;
        public String name;
        public String description;
        public String brand;
        public Gender gender;
    }

    @Data
    public static class AddVariantRequest {
        public BottleSize size;
        public BigDecimal price;
        public Integer stock;
        public String sku;
    }
}
