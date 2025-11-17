package com.kamilp.myshop.controller.api;

import com.kamilp.myshop.ItemOperation;
import com.kamilp.myshop.dto.CartDto;
import com.kamilp.myshop.mapper.CartMapper;
import com.kamilp.myshop.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartApiController {

    private final CartService cartService;
    private final CartMapper cartMapper;

    @Autowired
    public CartApiController(CartService cartService, CartMapper cartMapper) {
        this.cartService = cartService;
        this.cartMapper = cartMapper;
    }

    @GetMapping
    public ResponseEntity<CartDto> getCart() {
        return ResponseEntity.ok(cartMapper.toDto(cartService.getCart()));
    }

    @PostMapping("/items/{itemId}")
    public ResponseEntity<CartDto> addItem(@PathVariable Long itemId) {
        cartService.itemOperation(itemId, ItemOperation.INCREASE);
        return ResponseEntity.ok(cartMapper.toDto(cartService.getCart()));
    }

    @PatchMapping("/items/{itemId}/decrease")
    public ResponseEntity<CartDto> decreaseItem(@PathVariable Long itemId) {
        cartService.itemOperation(itemId, ItemOperation.DECREASE);
        return ResponseEntity.ok(cartMapper.toDto(cartService.getCart()));
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<CartDto> removeItem(@PathVariable Long itemId) {
        cartService.itemOperation(itemId, ItemOperation.REMOVE);
        return ResponseEntity.ok(cartMapper.toDto(cartService.getCart()));
    }

    @DeleteMapping
    public ResponseEntity<Void> clearCart() {
        cartService.clearCart();
        return ResponseEntity.noContent().build();
    }
}