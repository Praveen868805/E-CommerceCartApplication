package com.example.demo.service.impl;



import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Coupon;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CouponRepository;
import com.example.demo.service.CouponService;

@Service
@RequiredArgsConstructor
public class CouponServiceImpl implements CouponService {

    private final CouponRepository couponRepository;

    @Override
    public Coupon createCoupon(Coupon coupon) {
        return couponRepository.save(coupon);
    }

    @Override
    public Coupon getCoupon(String code) {

        return couponRepository.findByCode(code)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Coupon not found"));
    }
}