package com.kamilp.myshop.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor // Lombok generujący domyślny konstruktor bezargumentowy
@Getter // Lombok generujący gettery dla wszystkich pól
@Setter // Lombok generujący settery dla wszystkich pól
public class OrderDto {
    private String firstName;       // Imię klienta
    private String lastName;        // Nazwisko
    private String address;         // Adres dostawy
    private String postCode;        // Kod pocztowy
    private String city;            // Miasto
    private String delivery;
    private String paczkomatCode;
}
