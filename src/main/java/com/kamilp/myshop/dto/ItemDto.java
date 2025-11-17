package com.kamilp.myshop.dto;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class ItemDto {
    private Long id;
    private String name;
    private BigDecimal price;
    private String imgUrl;

    // Konstruktor bezargumentowy (Lombok @NoArgsConstructor)
    public ItemDto() {}

    public ItemDto(Long id, String name, BigDecimal price, String imgUrl) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.imgUrl = imgUrl;
    }
}