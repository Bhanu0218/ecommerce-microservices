package com.shoppy.orders.client;

import com.shoppy.orders.dto.ItemsIdsListDto;
import com.shoppy.orders.dto.ItemsResponseBulk;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ItemServiceClient {

    private final ItemClient itemClient;

    @Retry(name = "getItemsId", fallbackMethod = "getItemsInBulkFallback")
    @CircuitBreaker(name = "ItemServiceCB",fallbackMethod = "getItemsInBulkFallback")
    public ItemsResponseBulk getItemsInBulk(String correlationId, ItemsIdsListDto ids) {
        log.info("feign call to item service with correlationId : {}", correlationId);
        return itemClient.getItemsBulk(correlationId, ids);
    }

    public ItemsResponseBulk getItemsInBulkFallback(String correlationId, ItemsIdsListDto ids, Throwable e) {
        log.debug("item service unavailable for itemId : {} with correlationId : {}", ids, correlationId);

        throw new RuntimeException("item service unavailable for itemId : " + ids);
    }
}
