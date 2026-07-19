package com.shoppy.items.controller;

import com.shoppy.items.dto.ItemRequestDto;
import com.shoppy.items.dto.ItemResponseDto;
import com.shoppy.items.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final ItemService itemService;

    @PostMapping("/items")
    public ResponseEntity<?> createItem(@RequestBody ItemRequestDto dto) {
        ItemResponseDto response = itemService.createItem(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
