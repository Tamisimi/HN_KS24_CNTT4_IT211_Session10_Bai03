package org.example.session10.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.session10.dto.CartItemDTO;
import org.example.session10.entity.CartItem;
import org.example.session10.service.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(@Valid @RequestBody CartItemDTO dto) {
        log.info("=== BẮT ĐẦU REQUEST THÊM VÀO GIỎ HÀNG ===");
        CartItem saved = cartService.addToCart(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(@PathVariable String userId) {
        List<CartItem> cart = cartService.getCartByUserId(userId);
        return ResponseEntity.ok(cart);
    }
}