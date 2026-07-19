package com.shoppy.orders.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemsResponseBulk {

    private List<ItemSearchResponseDto> itemsIdsResponse;
}
