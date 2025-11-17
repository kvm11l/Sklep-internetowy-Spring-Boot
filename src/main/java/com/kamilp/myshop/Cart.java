package com.kamilp.myshop;

import com.kamilp.myshop.model.Item;
import lombok.Getter;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component // Adnotacja oznaczająca że klasa jest komponentem zarządzanym przez kontener Springa
@Scope(value = "session", proxyMode = ScopedProxyMode.TARGET_CLASS) // Określenie zakresu życia komponentu jako sesji użytkownika
@Getter // Lombok generujący gettery automatycznie
public class Cart {

    private List<CartItem> cartItems = new ArrayList<>();   // lista pozycji koszyka
    private int counter = 0;                                // licznik elementów w koszyku
    private BigDecimal sum = BigDecimal.ZERO;               // suma cen wszystkich elementów w koszyku

    public void addItem(Item item) { // metoda dodająca przedmiot do koszyka
        getCartItemByItem(item).ifPresentOrElse(
                CartItem::increaseCounter,
                () -> cartItems.add(new CartItem(item))
        );
        recalculatePriceAndCounter(); // przeliczenie sumy i licznika
    }

    public void decreaseItem(Item item) { // metoda usuwająca jedną sztukę przedmiotu z koszyka
        Optional<CartItem> oCartItem = getCartItemByItem(item);
        if (oCartItem.isPresent()) {
            CartItem cartItem = oCartItem.get();
            cartItem.decreaseCounter();             // zmniejszenie licznika
            if (cartItem.hasZeroItems()) {
                removeAllItems(item);               // jeśli licznik wynosi zero, usuń przedmiot z koszyka
            } else {
                recalculatePriceAndCounter();       // w przeciwnym przypadku przelicz sumę i licznik
            }
        }
        recalculatePriceAndCounter(); // przeliczenie sumy i licznika
    }

    public void removeAllItems(Item item) {                                     // metoda usuwająca cały dany przedmiot z koszyka
        cartItems.removeIf(i -> i.getItem().getId().equals(item.getId()));      // usunięcie wszystkich elementów o danym id
        recalculatePriceAndCounter();                                           // przeliczenie sumy i licznika
    }

    private void recalculatePriceAndCounter() {                                                     // metoda przeliczająca sumę cen i licznik elementów w koszyku
        sum = cartItems.stream().map(CartItem::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);  // obliczenie sumy cen
        counter = cartItems.stream().map(CartItem::getCounter).reduce(0, Integer::sum);     // obliczenie licznika elementów
    }

    private Optional<CartItem> getCartItemByItem(Item item) { // metoda pobierająca pozycję koszyka na podstawie przedmiotu
        return cartItems.stream()
                .filter(i -> i.idEquals(item))                  // filtruj elementy po identyfikatorze przedmiotu
                .findFirst();                                   // zwróć pierwszy pasujący element (jeśli istnieje)
    }

    public void clearCart() {          // metoda czyści koszyk
        cartItems.clear();              // usunięcie wszystkich elementów z koszyka
        counter = 0;                    // zresetowanie licznika
        sum = BigDecimal.ZERO;          // zresetowanie sumy
    }
}
