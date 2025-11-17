package com.kamilp.myshop.service;

import com.kamilp.myshop.Cart;
import com.kamilp.myshop.dto.OrderDto;
import com.kamilp.myshop.mapper.OrderMapper;
import com.kamilp.myshop.model.Item;
import com.kamilp.myshop.model.Order.Order;
import com.kamilp.myshop.model.Order.OrderItem;
import com.kamilp.myshop.repository.ItemRepository;
import com.kamilp.myshop.repository.order.OrderItemRepository;
import com.kamilp.myshop.repository.order.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final Cart cart;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ItemRepository itemRepository;
    private final OrderMapper orderMapper;

    @Autowired
    public OrderService(Cart cart, OrderRepository orderRepository,
                        OrderItemRepository orderItemRepository, ItemRepository itemRepository,
                        OrderMapper orderMapper) {
        this.cart = cart;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.itemRepository = itemRepository;
        this.orderMapper = orderMapper;
    }

    @Transactional // Dodaj transakcyjność
    public Order saveOrder(OrderDto orderDto) {
        // Mapuj DTO na encję Order
        Order order = orderMapper.mapToOrder(orderDto);

        // Zapisz order najpierw aby mieć orderId
        Order savedOrder = orderRepository.save(order);

        // Mapuj koszyk na OrderItems z przypisanym orderId
        List<OrderItem> orderItems = orderMapper.mapToOrderItemList(cart, savedOrder);

        // Zapisz OrderItems
        orderItemRepository.saveAll(orderItems);

        // Ustaw relację zwrotną
        // savedOrder.setOrderItems(orderItems); // jeśli Order ma listę orderItems

        cart.clearCart();
        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    @Transactional
    public boolean deleteOrder(Long id) {
        if (orderRepository.existsById(id)) {
            // Najpierw usuń OrderItems, potem Order
            orderItemRepository.deleteByOrderId(id);
            orderRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public BigDecimal calculateOrderTotal(Long orderId) {
        return orderItemRepository.findByOrderId(orderId).stream()
                .map(oi -> {
                    Item item = itemRepository.findById(oi.getItemId())
                            .orElseThrow(() -> new RuntimeException("Item not found with id: " + oi.getItemId()));
                    return item.getPrice().multiply(BigDecimal.valueOf(oi.getAmount()));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}