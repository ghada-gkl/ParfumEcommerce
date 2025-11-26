package com.example.demo.controller;

import com.example.demo.domain.Category;
import com.example.demo.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping
    public List<Category> all(){return categoryService.all();}

    @PostMapping
    public ResponseEntity<Category> create(@RequestBody Category c){
        return ResponseEntity.ok(categoryService.create(c));
    }
}
