package com.example.SpringDataJpa.controller;

import com.example.SpringDataJpa.dto.CreateOrderDto;
import com.example.SpringDataJpa.dto.OrderDto;
import com.example.SpringDataJpa.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users/{userId}/orders")    //as order is associated with each user, tightly linked with user
@AllArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDto> createOrder(@PathVariable Long userId, @RequestBody CreateOrderDto createOrderDto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(this.orderService.createOrder(userId, createOrderDto));
    }

    @GetMapping
    public ResponseEntity<List<OrderDto>> getOrdersByUserId(@PathVariable Long userId){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.orderService.getOrdersByUserId(userId));
    }

}
