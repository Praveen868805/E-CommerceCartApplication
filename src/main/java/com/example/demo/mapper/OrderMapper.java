package com.example.demo.mapper;

import com.example.demo.dto.OrderResponse;
import com.example.demo.entity.Order;

public class OrderMapper {

    private OrderMapper() {}

    public static OrderResponse toResponse(
            Order order) {

        return OrderResponse.builder()
                .orderId(order.getId())
                .userId(order.getUser().getId())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .build();
    }
}