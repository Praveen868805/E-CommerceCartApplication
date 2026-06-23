package com.example.demo.service;

import com.example.demo.dto.AddToCartRequest;
import com.example.demo.dto.CartResponse;
import com.example.demo.dto.UpdateCartRequest;

public interface CartService {

    void addToCart(AddToCartRequest request);

    void updateCart(UpdateCartRequest request);

    void removeFromCart(Long cartItemId);

    CartResponse viewCart(Long userId);
}