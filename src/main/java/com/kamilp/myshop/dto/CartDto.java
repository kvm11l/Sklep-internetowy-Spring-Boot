package com.kamilp.myshop.dto;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
// DTO (Data Transfer Object) reprezentująca koszyk w formacie odpowiedzi API
public class CartDto {
    private List<CartItemDto> items;        // lista produktów w koszyku w formacie DTO, tylko niezbędne informacje o produktach
    private BigDecimal totalAmount;         // kwota zamówienia w koszyku
    private int totalItems;                 // liczba sztuk wszystkich produktów w koszyku

    // konstruktor obiektu CartDto
    public CartDto(List<CartItemDto> items, BigDecimal totalAmount, int totalItems) {
        this.items = items;                     // lista pozycji w koszyku w formacie DTO
        this.totalAmount = totalAmount;         // łączna kwota zamówienia
        this.totalItems = totalItems;           // łączna liczba sztuk produktów
    }
}