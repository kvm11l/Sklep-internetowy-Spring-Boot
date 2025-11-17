package com.kamilp.myshop.controller.api;

import com.kamilp.myshop.dto.ItemDto;
import com.kamilp.myshop.mapper.ItemMapper;
import com.kamilp.myshop.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/items")
public class ItemApiController {

    private final CartService cartService;
    private final ItemMapper itemMapper;

    @Autowired
    public ItemApiController(CartService cartService, ItemMapper itemMapper) {
        this.cartService = cartService;
        this.itemMapper = itemMapper;
    }

    @GetMapping
    public ResponseEntity<List<ItemDto>> getAllItems() {
        List<ItemDto> items = cartService.getAllItems().stream()
                .map(itemMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(items);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemDto> getItem(@PathVariable Long id) {
        return cartService.getAllItems().stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .map(item -> ResponseEntity.ok(itemMapper.toDto(item)))
                .orElse(ResponseEntity.notFound().build());
    }
}