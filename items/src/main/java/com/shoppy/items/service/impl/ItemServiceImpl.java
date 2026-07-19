package com.shoppy.items.service.impl;

import com.shoppy.items.dto.*;
import com.shoppy.items.entity.Item;
import com.shoppy.items.exceptions.ItemNotFoundException;
import com.shoppy.items.repo.ItemRepository;
import com.shoppy.items.service.ItemService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    @Override
    public ItemResponseDto createItem(ItemRequestDto dto) {

        log.info("Invoked createItemApi");

        log.info("item is being created");


        Item item = Item.builder()
                .name(dto.getName().toLowerCase())
                .category(dto.getCategory().toLowerCase())
                .brand(dto.getBrand().toLowerCase())
                .price(dto.getPrice())
                .description(dto.getDescription())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        log.info("item is being saved to db");
        Item savedItem = itemRepository.save(item);
        log.info("item saved to db");

        log.info("returning itemResponseDto which is converted from item saved to db");
        return ItemResponseDto.builder()
                .id(savedItem.getId())
                .success(true)
                .message("Item created successfully with id : " + savedItem.getId())
                .build();
    }

    @Override
    public ItemSearchResponseDto getItems(String name) {

        log.info("retrieving item from db");

        log.info("using dao layer retrieving data from db");
        Item itemByName = itemRepository.findByName(name);

        if(itemByName == null) {
            log.error("item not found with name : {}", name);
            throw new RuntimeException("item not found with name : " + name);
        }

        log.info("item found with name : {}", name);

        log.info("returning itemSearchResponseDto which is converted from the item retrieved from db");
        return ItemSearchResponseDto.builder()
                .id(itemByName.getId())
                .name(itemByName.getName())
                .category(itemByName.getCategory())
                .brand(itemByName.getBrand())
                .price(itemByName.getPrice())
                .description(itemByName.getDescription())
                .build();

    }

    @Override
    @RateLimiter(name="getItemById", fallbackMethod = "getItemByIdFallback")
    public ItemSearchResponseDto getItemById(String correlationId, Long id) {

        log.info("getItemsById method invocation with correlationId:{}", correlationId);

        log.info("retrieving data from db by sending call via dao layer with correlationId:{}", correlationId);
        Item item = itemRepository.findById(id).orElseThrow(() -> new ItemNotFoundException("item not found with id : " + id));


        log.info("item retrieved with correlationId:{}", correlationId);

        log.info("returning ItemSearchResponseDto which is converted from item searched by id and retrieved from db with correlationId:{}", correlationId);
        return ItemSearchResponseDto.builder()
                .id(item.getId())
                .name(item.getName())
                .category(item.getCategory())
                .brand(item.getBrand())
                .price(item.getPrice())
                .description(item.getDescription())
                .build();

    }

    @Override
    public ItemsResponseBulk getItemsBulk(String correlationId, ItemsIdsListDto dto) {

        log.info("invoking bulk api response with correlation-id : {}", correlationId);

        List<Long> itemIds = dto.getItemsIds();

        List<Item> items = itemRepository.findAllById(itemIds);

        log.info("creating the list of ItemSearchResponseDtos with correlation-id : {}", correlationId);
        List<ItemSearchResponseDto> responses = items.stream()
                        .map(item -> ItemSearchResponseDto.builder()
                                .id(item.getId())
                                .name(item.getName())
                                .category(item.getCategory())
                                .brand(item.getBrand())
                                .price(item.getPrice())
                                .description(item.getDescription())
                                .build())
                        .toList();

        log.info("creating the itemsResponseBulk with correlation-id : {}", correlationId);
        return ItemsResponseBulk.builder()
                .itemsIdsResponse(responses)
                .build();
    }

    public ItemSearchResponseDto getItemByIdFallback(String correlationId, Long id, Throwable throwable) {

        log.debug("invoked ratelimiter fallback method implemented for getItemById method with correlationId:{}", correlationId);

        throw new RuntimeException("ratelimiter blocked the request");

//        return ItemSearchResponseDto.builder()
//                .id(0L)
//                .name("NA")
//                .category("NA")
//                .brand("NA")
//                .price(0.0)
//                .description("NA")
//                .build();
    }
}
