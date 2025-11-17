package com.kamilp.myshop.controller.api;

import com.kamilp.myshop.dto.OrderDto;
import com.kamilp.myshop.dto.OrderResponseDto;
import com.kamilp.myshop.mapper.OrderMapper;
import com.kamilp.myshop.model.Order.Order;
import com.kamilp.myshop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderApiController {

    private final OrderService orderService;
    private final OrderMapper orderMapper;

    @Autowired
    public OrderApiController(OrderService orderService, OrderMapper orderMapper) {
        this.orderService = orderService;
        this.orderMapper = orderMapper;
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDto>> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        List<OrderResponseDto> orderDtos = orders.stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(orderDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDto> getOrder(@PathVariable Long id) {
        return orderService.getOrderById(id)
                .map(order -> ResponseEntity.ok(convertToResponseDto(order)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<OrderResponseDto> createOrder(@RequestBody OrderDto orderDto) {
        Order order = orderMapper.mapToOrder(orderDto);
        Order savedOrder = orderService.saveOrder(orderDto);
        return ResponseEntity.created(URI.create("/api/orders/" + savedOrder.getOrderId()))
                .body(convertToResponseDto(savedOrder));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        if (orderService.deleteOrder(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    private OrderResponseDto convertToResponseDto(Order order) {
        OrderResponseDto dto = new OrderResponseDto();
        dto.setOrderId(order.getOrderId());
        dto.setFirstName(order.getFirstName());
        dto.setLastName(order.getLastName());
        dto.setAddress(order.getAddress());
        dto.setPostCode(order.getPostCode());
        dto.setCity(order.getCity());
        dto.setDelivery(order.getDelivery());
        dto.setPaczkomatCode(order.getPaczkomatCode());
        dto.setCreated(order.getCreated());
        dto.setTotalAmount(orderService.calculateOrderTotal(order.getOrderId()));
        return dto;
    }
}