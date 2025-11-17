package com.kamilp.myshop.service;

import com.kamilp.myshop.Cart;
import com.kamilp.myshop.ItemOperation;
import com.kamilp.myshop.model.Item;
import com.kamilp.myshop.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // klasa jest komponentem typu service
public class CartService {

    private final ItemRepository itemRepository;
    private final Cart cart;

    @Autowired // Adnotacja Springa oznaczająca wstrzykiwanie zależności przez konstruktor
    public CartService(ItemRepository itemRepository, Cart cart) {
        this.itemRepository = itemRepository;
        this.cart = cart;
    }


    public Cart getCart() {
        return cart;
    }


    public void clearCart() {
        cart.clearCart();
    }

    public List<Item> getAllItems() { // Metoda pobierająca wszystkie przedmioty z repozytorium
        return itemRepository.findAll();
    }

    public void itemOperation(Long itemId, ItemOperation itemOperation) { // Metoda wykonująca operacje na przedmiotach w koszyku
        Optional<Item> oItem = itemRepository.findById(itemId);
        if (oItem.isPresent()) {
            Item item = oItem.get();
            switch (itemOperation) {
                case INCREASE -> cart.addItem(item);
                case DECREASE -> cart.decreaseItem(item);
                case REMOVE -> cart.removeAllItems(item);
                default -> throw new IllegalArgumentException();
            }
        }
    }
}
