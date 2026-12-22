package com.example.SpringDataJpa.repository;

import com.example.SpringDataJpa.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);  //JPA will implement automatically and fn name should be like this only this means find all orders by this user id
}
