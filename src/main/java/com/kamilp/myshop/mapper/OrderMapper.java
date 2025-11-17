package com.kamilp.myshop.mapper;

import com.kamilp.myshop.Cart;
import com.kamilp.myshop.CartItem;
import com.kamilp.myshop.dto.OrderDto;
import com.kamilp.myshop.model.Order.Order;
import com.kamilp.myshop.model.Order.OrderItem;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class OrderMapper {

    public Order mapToOrder(OrderDto orderDto) {
        return Order.builder()
                .firstName(orderDto.getFirstName())
                .lastName(orderDto.getLastName())
                .address(orderDto.getAddress())
                .postCode(orderDto.getPostCode())
                .city(orderDto.getCity())
                .delivery(orderDto.getDelivery())
                .paczkomatCode(orderDto.getPaczkomatCode())
                .created(LocalDate.now())
                .build();
    }

    public List<OrderItem> mapToOrderItemList(Cart cart, Order order) {
        List<OrderItem> orderItems = new ArrayList<>();
        if (cart != null && cart.getCartItems() != null) {
            for (CartItem ci : cart.getCartItems()) {
                orderItems.add(new OrderItem(
                        order.getOrderId(),
                        ci.getItem().getId(),
                        ci.getCounter()
                ));
            }
        }
        return orderItems;
    }
}