package com.kamilp.myshop.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor //  konstruktor bezargumentowy
@Getter // gettery dla wszystkich pól
@Setter // settery dla wszystkich pól
@Entity // Adnotacja JPA oznaczająca, że klasa jest mapowana na tabelę bazy danych
public class Item {

    @Id // Adnotacja JPA oznaczająca pole jako klucz główny
    @GeneratedValue // Adnotacja JPA generująca automatycznie wartość dla klucza głównego
    private Long id;                // id przedmiotu
    private String name;            // nazwa przedmiotu
    private BigDecimal price;       // cena przedmiotu
    private String imgUrl;          // URL obrazu przedmiotu

    // Konstruktor z argumentami
    public Item(String name, BigDecimal price, String imgUrl) {
        this.name = name;
        this.price = price;
        this.imgUrl = imgUrl;
    }
}
