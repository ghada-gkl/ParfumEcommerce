package com.example.demo.controller;

import com.example.demo.domain.Cart;
import com.example.demo.service.CartService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {
    private final CartService cartService;

    @GetMapping
    public Cart get(){return cartService.getOrCreateOpenCart();}

    @PostMapping("/items")
    public Cart add(@RequestBody AddItemRequest req){
        return cartService.addItem(req.variantId, req.quantity);
    }

    @PutMapping("/items/{itemId}")
    public Cart update(@PathVariable Long itemId, @RequestBody UpdateQuantityRequest req){
        return cartService.updateQuantity(itemId, req.quantity);
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<Void> remove(@PathVariable Long itemId){
        cartService.removeItem(itemId);
        return ResponseEntity.noContent().build();
    }

    @Data
    public static class AddItemRequest {public Long variantId; public int quantity;}
    @Data
    public static class UpdateQuantityRequest {public int quantity;}
}
