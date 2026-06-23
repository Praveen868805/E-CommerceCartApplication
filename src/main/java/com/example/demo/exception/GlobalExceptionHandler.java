package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleResourceNotFound(
            ResourceNotFoundException ex) {

        ApiResponse<?> response =
                ApiResponse.builder()
                        .success(false)
                        .message(ex.getMessage())
                        .build();

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<ApiResponse<?>> handleStockException(
            InsufficientStockException ex) {

        ApiResponse<?> response =
                ApiResponse.builder()
                        .success(false)
                        .message(ex.getMessage())
                        .build();

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PaymentFailedException.class)
    public ResponseEntity<ApiResponse<?>> handlePaymentException(
            PaymentFailedException ex) {

        ApiResponse<?> response =
                ApiResponse.builder()
                        .success(false)
                        .message(ex.getMessage())
                        .build();

        return new ResponseEntity<>(response, HttpStatus.PAYMENT_REQUIRED);
    }

    @ExceptionHandler(CouponExpiredException.class)
    public ResponseEntity<ApiResponse<?>> handleCouponException(
            CouponExpiredException ex) {

        ApiResponse<?> response =
                ApiResponse.builder()
                        .success(false)
                        .message(ex.getMessage())
                        .build();

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleValidationException(
            MethodArgumentNotValidException ex) {

        String errorMessage =
                ex.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage();

        ApiResponse<?> response =
                ApiResponse.builder()
                        .success(false)
                        .message(errorMessage)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleGenericException(
            Exception ex) {

        ApiResponse<?> response =
                ApiResponse.builder()
                        .success(false)
                        .message(ex.getMessage())
                        .build();

        return new ResponseEntity<>(
                response,
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}