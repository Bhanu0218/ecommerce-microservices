package com.shoppy.orders.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderResponseDto {
    private Long orderId;

    private Long userId;

    private BigDecimal totalAmount;

    private String status;

    private List<OrderItemsResponseDto> items;

    private LocalDateTime createdAt;
}
