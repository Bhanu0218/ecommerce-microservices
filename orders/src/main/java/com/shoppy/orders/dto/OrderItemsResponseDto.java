package com.shoppy.orders.dto;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemsResponseDto {

    private Long id;

    private String name;

    private String category;

    private String brand;

    private Double price;

    private Integer quantity;

}
