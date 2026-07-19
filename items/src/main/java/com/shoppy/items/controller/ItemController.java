package com.shoppy.items.controller;

import com.shoppy.items.dto.ItemSearchResponseDto;
import com.shoppy.items.dto.ItemsIdsListDto;
import com.shoppy.items.dto.ItemsResponseBulk;
import com.shoppy.items.service.ItemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/")
@RequiredArgsConstructor
@Slf4j
public class ItemController {

    private final ItemService itemService;

    @GetMapping("/items")
    public ResponseEntity<ItemSearchResponseDto> getItems(@RequestParam String name) {
        ItemSearchResponseDto dto = itemService.getItems(name.toLowerCase());
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/items/{id}")
    public ResponseEntity<ItemSearchResponseDto> getItemsById(@RequestHeader("shoppy-correlation-id") String correlationId, @PathVariable Long id) {
        log.debug("shoppy's correlation-id found : {}", correlationId);
        ItemSearchResponseDto dto = itemService.getItemById(correlationId, id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/items/bulk")
    public ResponseEntity<ItemsResponseBulk> getItemsInBulk(@RequestHeader("shoppy-correlation-id") String correlationId, @RequestBody ItemsIdsListDto dto) {
        log.debug("shoppy's correlation-id found : {}", correlationId);
        ItemsResponseBulk bulk = itemService.getItemsBulk(correlationId, dto);
        return ResponseEntity.ok(bulk);
    }
}
