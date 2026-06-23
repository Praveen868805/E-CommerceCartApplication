package com.example.demo.service;

import com.example.demo.entity.Coupon;

public interface CouponService {

    Coupon createCoupon(Coupon coupon);

    Coupon getCoupon(String code);
}