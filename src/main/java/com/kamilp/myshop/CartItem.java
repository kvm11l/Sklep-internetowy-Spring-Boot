package com.kamilp.myshop;

import com.kamilp.myshop.model.Item;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class CartItem {
    private Item item;              // przedmiot w koszyku
    private int counter;            // licznik przedmiotów
    private BigDecimal price;       // cena całkowita

    public CartItem(Item item) {                    // konstruktor klasy CartItem
        this.item = item;
        this.counter = 1;                           // domyślnie zawsze jest przynajmniej jedna sztuka przedmiotu
        this.price = item.getPrice();               // cena początkowa to cena pojedynczej sztuki
    }

    public void increaseCounter() {                 // metoda zwiększająca licznik przedmiotów w koszyku
        counter++;                                  // zwiększenie licznika
        recalculate();                              // przeliczenie ceny
    }

    public void decreaseCounter() {             // metoda zmniejszająca licznik przedmiotów w koszyku
        if (counter > 0) {                      // sprawdzenie, czy istnieje chociaż jedna sztuka przedmiotu w koszyku
            counter--;                          // zmniejszenie licznika
            recalculate();                      // przeliczenie ceny
        }
    }

    public boolean hasZeroItems() {      // metoda sprawdzająca, czy liczba sztuk przedmiotu w koszyku wynosi zero
        return counter == 0;             // zwraca true, jeśli liczba sztuk wynosi zero
    }

    private void recalculate() {                                        // metoda przeliczająca cenę całkowitą na podstawie liczby sztuk
        price = item.getPrice().multiply(new BigDecimal(counter));      // nowa cena to cena pojedynczej sztuki pomnożona przez liczbę sztuk
    }

    public boolean idEquals(Item item) {                                // metoda porównująca identyfikatory przedmiotów
        return this.item.getId().equals(item.getId());                  // zwraca true, jeśli identyfikatory są takie same
    }
}
