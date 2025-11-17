package com.kamilp.myshop.dto;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class OrderResponseDto {
    private Long orderId;
    private String firstName;
    private String lastName;
    private String address;
    private String postCode;
    private String city;
    private String delivery;
    private String paczkomatCode;
    private LocalDate created;
    private BigDecimal totalAmount;

    // Konstruktory, gettery, settery (Lombok)
}