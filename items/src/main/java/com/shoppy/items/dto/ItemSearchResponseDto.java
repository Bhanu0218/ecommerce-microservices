package com.shoppy.items.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemSearchResponseDto {

    private Long id;

    private String name;

    private String category;

    private String brand;

    private Double price;

    private String description;
}
