package com.kamilp.myshop.controller;

import com.kamilp.myshop.Cart;
import com.kamilp.myshop.ItemOperation;
import com.kamilp.myshop.model.Item;
import com.kamilp.myshop.repository.ItemRepository;
import com.kamilp.myshop.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller                                                                             // kontroler obsługujący żądania HTTP
public class HomeController {

    private final CartService cartService;

    @Autowired
    public HomeController(CartService cartService) {
        this.cartService = cartService;                                                 // konstruktor z wstrzykiwaniem zależności `CartService`
    }

    @GetMapping("/")                                                                    // mappowanie żądania GET do root URL "/"
    public String home(Model model){
        List <Item> items = cartService.getAllItems();                                  // pobiera wszystkie elementy z `CartService`
        model.addAttribute("items", items);                                 // dodaje listę elementów do modelu, aby mogły być używane w widoku
        return "home";                                                                  // zwraca nazwę widoku "home" (np. home.html)
    }

    @GetMapping("/add/{itemId}")                                                            // mappowanie żądania GET do URL "/add/{itemId}"
    public String addItemToCart(@PathVariable("itemId") Long itemId, Model model){          // `itemId` jest pobierane z URL
        cartService.itemOperation(itemId, ItemOperation.INCREASE);                          // wywołuje operację zwiększenia ilości przedmiotu w koszyku
        model.addAttribute("items", cartService.getAllItems());                 // dodaje zaktualizowaną listę elementów do modelu
        return "home";                                                                      // zwraca nazwę widoku "home" (np. home.html)
    }
}
