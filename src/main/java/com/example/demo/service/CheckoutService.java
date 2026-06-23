package com.example.demo.service;

import com.example.demo.dto.CheckoutRequest;
import com.example.demo.dto.OrderResponse;

public interface CheckoutService {

    OrderResponse checkout(CheckoutRequest request);
}