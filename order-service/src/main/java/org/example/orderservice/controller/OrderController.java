package org.example.orderservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.orderservice.UserClient;
import org.example.orderservice.model.UserDto;
import org.example.orderservice.model.Order;
import org.example.orderservice.model.OrderResponse;
import org.example.orderservice.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderRepository orderRepository;
    private final UserClient userClient;

    @GetMapping("/{id}")
    public OrderResponse getOrderById(@PathVariable Long id) {
        Order order = orderRepository.findById(id).orElseThrow();

        // Gọi user-service bằng Feign
        UserDto user = userClient.getUserById(order.getUserId());

        return new OrderResponse(order.getId(), order.getProduct(), order.getPrice(), user);
    }


    @PostMapping
    public Order createOrder(@RequestBody Order order){
        return orderRepository.save(order);
    }

    @GetMapping
    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }
}
