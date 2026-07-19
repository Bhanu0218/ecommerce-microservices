package com.shoppy.orders.service.serviceImpl;

import com.shoppy.orders.client.ItemServiceClient;
import com.shoppy.orders.dto.*;
import com.shoppy.orders.entity.Order;
import com.shoppy.orders.entity.OrderItem;
import com.shoppy.orders.enums.OrderStatus;
import com.shoppy.orders.mapper.Mapper;
import com.shoppy.orders.repo.OrderRepository;
import com.shoppy.orders.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final ItemServiceClient itemServiceClient;

    @Override
    @Transactional
    public CreateOrderResponseDto createOrder(String correlationId, CreateOrderRequest request) {

        log.info("starting order creation with correlationId : {}", correlationId);

        List<Long> itemIds = request.getItems().stream().map(OrderItemRequest::getItemId).toList();

        ItemsIdsListDto listOfIds = ItemsIdsListDto.builder()
                .itemsIds(itemIds)
                .build();

        ItemsResponseBulk bulk = itemServiceClient.getItemsInBulk(correlationId, listOfIds);

//         phase - 1 fetch and validate items
        Map<Long, ItemSearchResponseDto> itemsMap = bulk.getItemsIdsResponse()
                .stream().collect(Collectors.toMap((ItemSearchResponseDto::getId), Function.identity()));


//        for(OrderItemRequest items : request.getItems()) {
//
//            log.info("fetching items from item service with correlationId : {}", correlationId);
//
//            ItemSearchResponseDto itemsById = itemServiceClient.getItemsById(correlationId, items.getItemId());
//
//            if(itemsById == null) {
//                log.error("unable to fetch items with id : {} with correlationId : {}", items.getItemId(), correlationId);
//
//                throw new RuntimeException("unable to fetch items with id : " + items.getItemId());
//            }
//
//
//            itemsMap.put(items.getItemId(), itemsById);
//
//            log.info("item fetched successfully with id : {} with correlationId : {}", items.getItemId(), correlationId);
//        }

        // phase - 2 build order aggregate

        log.info("building order aggregate with correlationId : {}", correlationId);

        Order order = new Order();

        order.setUserId(request.getUserId());

        List<OrderItem> orderItems = new ArrayList<>();

        BigDecimal total = BigDecimal.ZERO;

        for(OrderItemRequest itemRequest : request.getItems()) {
            ItemSearchResponseDto dto = itemsMap.get(itemRequest.getItemId());

            OrderItem orderItem = OrderItem.builder()
                    .itemId(dto.getId())
                    .itemName(dto.getName())
                    .itemCategory(dto.getCategory())
                    .itemBrand(dto.getBrand())
                    .price(dto.getPrice())
                    .quantity(itemRequest.getQuantity())
                    .order(order)
                    .build();

            orderItems.add(orderItem);

            total = total.add(
                    BigDecimal.valueOf(dto.getPrice())
                            .multiply(BigDecimal.valueOf(orderItem.getQuantity())));

            log.info("order item created successfully with id : {} with correlationId : {}", itemRequest.getItemId(), correlationId);
        }

        // phase - 3 final domain validation
        if(orderItems.isEmpty()) {
            log.error("can't able to create order with empty items with correlationId : {}", correlationId);

            throw new RuntimeException("unable to create order with empty items");
        }

        // phase - 4 prepare order entity

        order.setTotalAmount(total);

        order.setStatus(OrderStatus.CREATED);

        order.setOrderItems(orderItems);

        order.setCreatedAt(LocalDateTime.now());

        log.info("order aggregate prepared successfully with total : {} with correlationId:{}", total,correlationId);

        //phase- 5 persist

        log.info("saving order with correlationId : {}", correlationId);

        Order save = orderRepository.save(order);

        log.info("order saved successfully with orderId : {} with correlationId:{}", save.getOrderId(), correlationId);

        // phase - 6 response
        return Mapper.mapToDto(save);

    }
}
