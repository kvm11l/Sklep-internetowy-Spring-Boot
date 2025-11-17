package com.kamilp.myshop.model.Order;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity // Adnotacja JPA oznaczająca, że klasa jest mapowana na tabelę bazy danych
@NoArgsConstructor // Lombok generujący domyślny konstruktor bezargumentowy
@Getter // Adnotacja Lombok generująca gettery dla wszystkich pól
@Builder // Adnotacja Lombok umożliwiająca budowanie instancji klasy za pomocą wzorca builder
@AllArgsConstructor(access = AccessLevel.PRIVATE) // Adnotacja Lombok generująca konstruktor z wszystkimi argumentami z prywatnym dostępem
@Table(name = "orders") // Adnotacja JPA określająca nazwę tabeli w bazie danych
public class Order {

    @Id // Adnotacja JPA oznaczająca pole jako klucz główny
    @GeneratedValue // Adnotacja JPA generująca automatycznie wartość dla klucza głównego
    private Long orderId;

    private String firstName;       // Imię klienta
    private String lastName;        // Nazwisko klienta
    private String address;         // Adres klienta
    private String postCode;        // Kod pocztowy klienta
    private String city;            // Miasto klienta
    private String delivery;
    private String paczkomatCode;
    private LocalDate created;      // Data utworzenia zamówienia

    // Relacja jeden do wielu między Order a OrderItem
    @OneToMany // Adnotacja JPA oznaczająca relację jeden do wielu
    @JoinColumn(name = "orderId") // Adnotacja JPA określająca kolumnę dołączającą w tabeli OrderItem
    private List<OrderItem> orderItems; // Lista elementów zamówienia
}
