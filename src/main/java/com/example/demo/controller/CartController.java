package com.example.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.AddToCartRequest;
import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.CartResponse;
import com.example.demo.dto.UpdateCartRequest;
import com.example.demo.service.CartService;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<String>> addToCart(
            @Valid @RequestBody AddToCartRequest request) {

        cartService.addToCart(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<String>builder()
                        .success(true)
                        .message("Product added to cart")
                        .data(null)
                        .build());
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse<String>> updateCart(
            @Valid @RequestBody UpdateCartRequest request) {

        cartService.updateCart(request);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .success(true)
                        .message("Cart updated successfully")
                        .build()
        );
    }

    @DeleteMapping("/remove/{cartItemId}")
    public ResponseEntity<ApiResponse<String>> removeFromCart(
            @PathVariable Long cartItemId) {

        cartService.removeFromCart(cartItemId);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .success(true)
                        .message("Item removed from cart")
                        .build()
        );
    }

    @GetMapping("/{userId}")
    public ResponseEntity<CartResponse> viewCart(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                cartService.viewCart(userId)
        );
    }
}