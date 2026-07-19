package com.shoppy.orders.client;

import com.shoppy.orders.dto.ItemsIdsListDto;
import com.shoppy.orders.dto.ItemsResponseBulk;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "ITEMS")
public interface ItemClient {

    @PostMapping("/api/v1/items/bulk")
    ItemsResponseBulk getItemsBulk(
            @RequestHeader("shoppy-correlation-id")
            String correlationId,
            @RequestBody ItemsIdsListDto itemIds
    );
}
