package com.kamilp.myshop.model.Order;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity // Adnotacja JPA oznaczająca, że klasa jest mapowana na tabelę bazy danych
@NoArgsConstructor
@Getter // gettery dla wszystkich pól
public class OrderItem {

    @Id // Adnotacja JPA oznaczająca pole jako klucz główny
    @GeneratedValue                 // Adnotacja JPA generująca automatycznie wartość dla klucza głównego
    private Long orderItemId;       // Identyfikator elementu zamówienia
    private Long orderId;           // Identyfikator zamówienia, do którego należy element
    private Long itemId;            // Identyfikator przedmiotu, który jest elementem zamówienia
    private int amount;             // Ilość danego przedmiotu w zamówieniu

    // Konstruktor z argumentami
    public OrderItem(Long orderId, Long itemId, int amount) {
        this.orderId = orderId;
        this.itemId = itemId;
        this.amount = amount;
    }
}
