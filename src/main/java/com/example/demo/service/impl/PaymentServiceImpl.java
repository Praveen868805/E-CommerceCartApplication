package com.example.demo.service.impl;

import org.springframework.stereotype.Service;

import com.example.demo.service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Override
    public boolean processPayment() {

        return Math.random() > 0.3;
    }
}