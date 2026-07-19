package com.shoppy.items.service;

import com.shoppy.items.dto.*;

public interface ItemService {

    ItemResponseDto createItem(ItemRequestDto dto);

    ItemSearchResponseDto getItems(String name);

    ItemSearchResponseDto getItemById(String correlationId, Long id);

    ItemsResponseBulk getItemsBulk(String correlationId, ItemsIdsListDto dto);
}
