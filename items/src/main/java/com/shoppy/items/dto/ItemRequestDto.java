package com.shoppy.items.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemRequestDto {

    private Long id;

    private String name;

    private String category;

    private String brand;

    private Double price;

    private String description;
}
