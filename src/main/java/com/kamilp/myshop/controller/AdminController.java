package com.kamilp.myshop.controller;

import com.kamilp.myshop.model.Item;
import com.kamilp.myshop.model.Order.Order;
import com.kamilp.myshop.repository.ItemRepository;
import com.kamilp.myshop.repository.order.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller // kontroler Spring
@RequestMapping("/admin") // mapuj żądania HTTP zaczynające się od "/admin" do tej klasy
public class AdminController {

    private final ItemRepository itemRepository;    // repozytorium do zarządzania obiektami Item
    private final OrderRepository orderRepository;  // repozytorium do zarządzania obiektami Order

    @Autowired // Wstrzykiwanie zależności przez konstruktor
    public AdminController(ItemRepository itemRepository, OrderRepository orderRepository) {
        this.itemRepository = itemRepository;
        this.orderRepository = orderRepository;
    }

    @GetMapping                                             // mapuje żądania GET na "/admin"
    public String adminPage(Model model) {
        model.addAttribute("item", new Item()); // dodaje nowy obiekt Item do modelu
        return "adminview/addItem";                         // zwraca widok "adminview/addItem"
    }

    @PostMapping("/addItem")        // mapuje żądania POST na "/admin/addItem"
    public String addItem(Item item) {
        itemRepository.save(item);  // zapisuje obiekt Item w repozytorium
        return "redirect:/";        // przekierowuje na stronę główną
    }

    @GetMapping("/showorders")              // mapuje żądania GET na "/admin/showorders"
    @ResponseBody                           // oznacza, że zwrócona wartość będzie odpowiedzią HTTP bezpośrednio w ciele odpowiedzi
    public List<Order> showOrders() {
        return orderRepository.findAll();   // zwraca listę wszystkich zamówień
    }
}
