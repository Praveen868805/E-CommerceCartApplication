package com.example.demo.mapper;



import java.math.BigDecimal;
import java.util.List;

import com.example.demo.dto.CartItemResponse;
import com.example.demo.dto.CartResponse;
import com.example.demo.entity.Cart;
import com.example.demo.entity.CartItem;

public class CartMapper {

    private CartMapper() {}

    public static CartResponse toResponse(Cart cart) {

        List<CartItemResponse> items =
                cart.getItems()
                        .stream()
                        .map(CartMapper::mapItem)
                        .toList();

        BigDecimal total =
                items.stream()
                        .map(CartItemResponse::getSubTotal)
                        .reduce(BigDecimal.ZERO,
                                BigDecimal::add);

        return CartResponse.builder()
                .cartId(cart.getId())
                .userId(cart.getUser().getId())
                .items(items)
                .totalAmount(total)
                .build();
    }

    private static CartItemResponse mapItem(
            CartItem item) {

        BigDecimal subTotal =
                item.getProduct()
                        .getPrice()
                        .multiply(
                                BigDecimal.valueOf(
                                        item.getQuantity()));

        return CartItemResponse.builder()
                .productId(item.getProduct().getId())
                .productName(item.getProduct().getName())
                .quantity(item.getQuantity())
                .price(item.getProduct().getPrice())
                .subTotal(subTotal)
                .build();
    }
}