package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Coupon;
import com.example.demo.service.CouponService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

    @PostMapping
    public ResponseEntity<Coupon> createCoupon(
            @RequestBody Coupon coupon) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(couponService.createCoupon(coupon));
    }

    @GetMapping("/{code}")
    public ResponseEntity<Coupon> getCoupon(
            @PathVariable String code) {

        return ResponseEntity.ok(
                couponService.getCoupon(code)
        );
    }
}