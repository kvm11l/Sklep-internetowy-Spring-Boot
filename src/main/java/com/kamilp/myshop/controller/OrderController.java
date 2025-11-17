package com.kamilp.myshop.controller;

import com.kamilp.myshop.ItemOperation;
import com.kamilp.myshop.dto.OrderDto;
import com.kamilp.myshop.service.CartService;
import com.kamilp.myshop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/order")
public class OrderController {

    private final CartService cartService;
    private final OrderService orderService;

    @Autowired
    public OrderController(CartService cartService, OrderService orderService) {
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @GetMapping("/cart")
    public String showCart(){
        return "cartView";
    }

    @GetMapping("/increase/{itemId}")
    public String increaseItem(@PathVariable("itemId") Long itemId){
        cartService.itemOperation(itemId, ItemOperation.INCREASE);
        return "redirect:/order/cart"; // Zmiana na redirect aby uniknąć problemów z F5
    }

    @GetMapping("/decrease/{itemId}")
    public String decreaseItem(@PathVariable("itemId") Long itemId){
        cartService.itemOperation(itemId, ItemOperation.DECREASE);
        return "redirect:/order/cart"; // Zmiana na redirect
    }

    @GetMapping("/remove/{itemId}")
    public String removeItemsFromCart(@PathVariable("itemId") Long itemId){
        cartService.itemOperation(itemId, ItemOperation.REMOVE);
        return "redirect:/order/cart"; // Zmiana na redirect
    }

    @GetMapping("/summary")
    public String showSummary(){
        return "summary";
    }

    @PostMapping("/saveorder")
    public String saveOrder(@ModelAttribute OrderDto orderDto, RedirectAttributes redirectAttributes) {
        // Dodaj @ModelAttribute aby Spring poprawnie mapował formularz
        orderService.saveOrder(orderDto);
        redirectAttributes.addFlashAttribute("orderConfirmed", true);
        return "redirect:/order/summary";
    }
}