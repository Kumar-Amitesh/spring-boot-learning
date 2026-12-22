package com.example.SpringDataJpa.service;

import com.example.SpringDataJpa.dto.CreateOrderDto;
import com.example.SpringDataJpa.dto.OrderDto;
import com.example.SpringDataJpa.dto.UserDto;
import com.example.SpringDataJpa.entities.Order;
import com.example.SpringDataJpa.entities.User;
import com.example.SpringDataJpa.repository.OrderRepository;
import com.example.SpringDataJpa.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderDto createOrder(Long userId, CreateOrderDto createOrderDto) {
        User user = this.userRepository.findById(userId).orElseThrow();
        Order order = new Order();
        order.setUser(user);
        order.setProductName(createOrderDto.getProductName());

        Order savedorder = this.orderRepository.save(order);
        return new OrderDto(savedorder.getId(), savedorder.getProductName(), new UserDto(savedorder.getUser().getId(), savedorder.getUser().getName(), savedorder.getUser().getEmail()));
    }

    public List<OrderDto> getOrdersByUserId(Long userId) {
        List<Order> orders= this.orderRepository.findByUserId(userId);
        List<OrderDto> orderDtos = new ArrayList<>();
        orders.forEach(order -> {
            OrderDto orderDto = new OrderDto(order.getId(), order.getProductName(), new UserDto(order.getUser().getId(), order.getUser().getName(), order.getUser().getEmail()));
            orderDtos.add(orderDto);
        });
        return orderDtos;
    }
}
