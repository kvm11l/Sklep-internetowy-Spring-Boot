package com.kamilp.myshop.mapper;

import com.kamilp.myshop.model.Item;
import com.kamilp.myshop.dto.ItemDto;
import org.springframework.stereotype.Component;

@Component
public class ItemMapper {

    public ItemDto toDto(Item item) {
        if (item == null) {
            return null;
        }

        return new ItemDto(
                item.getId(),
                item.getName(),
                item.getPrice(),
                item.getImgUrl()
        );
    }

    public Item toEntity(ItemDto itemDto) {
        if (itemDto == null) {
            return null;
        }

        Item item = new Item();
        item.setId(itemDto.getId());
        item.setName(itemDto.getName());
        item.setPrice(itemDto.getPrice());
        item.setImgUrl(itemDto.getImgUrl());

        return item;
    }
}