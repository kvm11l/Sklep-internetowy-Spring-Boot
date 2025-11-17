package com.kamilp.myshop.dto;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class CartItemDto {
    private Long itemId;
    private String name;
    private BigDecimal price;
    private int quantity;
    private BigDecimal totalPrice;
    private String imageUrl;

    public CartItemDto(Long itemId, String name, BigDecimal price, int quantity,
                       BigDecimal totalPrice, String imageUrl) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.imageUrl = imageUrl;
    }
}