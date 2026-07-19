package com.shoppy.orders.service;


import com.shoppy.orders.dto.CreateOrderRequest;
import com.shoppy.orders.dto.CreateOrderResponseDto;

public interface OrderService{
    CreateOrderResponseDto createOrder(String correlationId, CreateOrderRequest request);


}
