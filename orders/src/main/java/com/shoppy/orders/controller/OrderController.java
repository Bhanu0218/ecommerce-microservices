package com.shoppy.orders.controller;

import com.shoppy.orders.dto.CreateOrderRequest;
import com.shoppy.orders.dto.CreateOrderResponseDto;
import com.shoppy.orders.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/orders")
    public ResponseEntity<CreateOrderResponseDto> createOrder(@RequestHeader("shoppy-correlation-id") String correlationId, @RequestBody CreateOrderRequest request) {
        return new ResponseEntity<>(orderService.createOrder(correlationId, request), HttpStatus.CREATED);
    }
}
