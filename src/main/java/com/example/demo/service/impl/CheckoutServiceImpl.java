package com.example.demo.service.impl;



import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.*;
import com.example.demo.entity.*;
import com.example.demo.exception.*;
import com.example.demo.repository.*;
import com.example.demo.service.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CheckoutServiceImpl implements CheckoutService {

    private final CartRepository cartRepository;
    private final CouponRepository couponRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartItemRepository cartItemRepository;
    private final PaymentService paymentService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrderResponse checkout(CheckoutRequest request) {

        Cart cart = cartRepository.findByUserId(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cart not found"));

        if (cart.getItems().isEmpty()) {
            throw new ResourceNotFoundException("Cart is empty");
        }

        /*
         * Step 1: Validate Stock
         */

        for (CartItem item : cart.getItems()) {

            Product product = item.getProduct();

            if (product.getStockQuantity() < item.getQuantity()) {

                throw new InsufficientStockException(
                        product.getName() + " has only "
                                + product.getStockQuantity()
                                + " items available"
                );
            }
        }

        /*
         * Step 2: Calculate Total
         */

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CartItem item : cart.getItems()) {

            BigDecimal itemTotal =
                    item.getProduct()
                            .getPrice()
                            .multiply(
                                    BigDecimal.valueOf(
                                            item.getQuantity()));

            totalAmount = totalAmount.add(itemTotal);
        }

        /*
         * Step 3: Apply Coupon
         */

        if (request.getCouponCode() != null &&
                !request.getCouponCode().isBlank()) {

            Coupon coupon = couponRepository
                    .findByCode(request.getCouponCode())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Coupon not found"));

            if (coupon.getExpiryDate()
                    .isBefore(LocalDate.now())) {

                throw new CouponExpiredException(
                        "Coupon has expired");
            }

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

            totalAmount = totalAmount.subtract(discount);

            if (totalAmount.compareTo(BigDecimal.ZERO) < 0) {
                totalAmount = BigDecimal.ZERO;
            }
        }

        /*
         * Step 4: Create Order
         */

        Order order = Order.builder()
                .user(cart.getUser())
                .totalAmount(totalAmount)
                .status("PENDING")
                .createdAt(LocalDateTime.now())
                .build();

        order = orderRepository.save(order);

        /*
         * Step 5: Create Order Items
         */

        for (CartItem item : cart.getItems()) {

            OrderItem orderItem =
                    OrderItem.builder()
                            .order(order)
                            .product(item.getProduct())
                            .quantity(item.getQuantity())
                            .price(item.getProduct().getPrice())
                            .build();

            orderItemRepository.save(orderItem);
        }

        /*
         * Step 6: Payment Processing
         */

        boolean paymentSuccess =
                paymentService.processPayment();

        if (!paymentSuccess) {

            throw new PaymentFailedException(
                    "Payment failed. Transaction rolled back.");
        }

        /*
         * Step 7: Reduce Inventory
         */

        for (CartItem item : cart.getItems()) {

            Product product = item.getProduct();

            product.setStockQuantity(
                    product.getStockQuantity()
                            - item.getQuantity());

            productRepository.save(product);
        }

        /*
         * Step 8: Update Order Status
         */

        order.setStatus("SUCCESS");

        orderRepository.save(order);

        /*
         * Step 9: Clear Cart
         */

        cartItemRepository.deleteAll(cart.getItems());

        /*
         * Step 10: Return Response
         */

        return OrderResponse.builder()
                .orderId(order.getId())
                .userId(order.getUser().getId())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .build();
    }
}