package com.kamilp.myshop.mapper;

import com.kamilp.myshop.Cart;
import com.kamilp.myshop.CartItem;
import com.kamilp.myshop.dto.CartDto;
import com.kamilp.myshop.dto.CartItemDto;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
// konwertuje obiekt biznesowy Cart na obiekt DTO do odpowiedzi API
public class CartMapper {
    public CartDto toDto(Cart cart) {
        return new CartDto(
                cart.getCartItems().stream()            // mapowanie listy CartItem na CartItemDto przy użyciu Stream API
                        .map(this::toItemDto)           // dla każdego elementu toItemDto
                        .collect(Collectors.toList()),      // zbierz wyniki do listy
                cart.getSum(),                              // suma koszyka pobrana bezpośrednio z obiektu Cart
                cart.getCartItems().stream()        // obliczenie łącznej liczby sztuk wszystkich produktów
                        .mapToInt(CartItem::getCounter)             // pobierz ilość dla każdej pozycji
                        .sum()                              // zsumuj
        );
    }
// konwertuje pojedynczy CartItem na CartItemDto
    private CartItemDto toItemDto(CartItem cartItem) {              // cartItem pojedyncza pozycja w koszyku, zwraca pozycje koszyka w formacie DTO
        return new CartItemDto(
                cartItem.getItem().getId(),
                cartItem.getItem().getName(),
                cartItem.getItem().getPrice(),
                cartItem.getCounter(),
                cartItem.getPrice(),
                cartItem.getItem().getImgUrl()
        );
    }
}
