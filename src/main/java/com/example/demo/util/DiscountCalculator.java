package com.example.demo.util;



import java.math.BigDecimal;

import com.example.demo.entity.Coupon;

public class DiscountCalculator {

    private DiscountCalculator() {}

    public static BigDecimal calculateDiscount(
            BigDecimal totalAmount,
            Coupon coupon) {

        BigDecimal discount;

        if ("PERCENTAGE".equalsIgnoreCase(
                coupon.getDiscountType())) {

            discount =
                    totalAmount.multiply(
                            coupon.getDiscountValue())
                            .divide(BigDecimal.valueOf(100));

        } else {

            discount = coupon.getDiscountValue();
        }

        return totalAmount.subtract(discount);
    }
}