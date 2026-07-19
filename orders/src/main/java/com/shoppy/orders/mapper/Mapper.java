package com.shoppy.orders.mapper;

import com.shoppy.orders.dto.CreateOrderResponseDto;
import com.shoppy.orders.dto.OrderItemsResponseDto;
import com.shoppy.orders.entity.Order;
import com.shoppy.orders.entity.OrderItem;

import java.util.ArrayList;
import java.util.List;

public class Mapper {

    public static CreateOrderResponseDto mapToDto(Order order) {


        List<OrderItemsResponseDto> items = new ArrayList<>();
        for(OrderItem orderItem : order.getOrderItems()) {
            OrderItemsResponseDto dto = OrderItemsResponseDto.builder()
                    .id(orderItem.getItemId())
                    .name(orderItem.getItemName())
                    .category(orderItem.getItemCategory())
                    .brand(orderItem.getItemBrand())
                    .price(orderItem.getPrice())
                    .quantity(orderItem.getQuantity())
                    .build();
            items.add(dto);
        }

        return CreateOrderResponseDto.builder()
                .orderId(order.getOrderId())
                .userId(order.getUserId())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus().toString())
                .items(items)
                .createdAt(order.getCreatedAt())
                .build();
    }
}
