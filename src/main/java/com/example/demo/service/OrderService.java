package com.example.demo.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.demo.dto.OrderResponse;

public interface OrderService {

    Page<OrderResponse> getOrdersByUser(
            Long userId,
            Pageable pageable
    );
}