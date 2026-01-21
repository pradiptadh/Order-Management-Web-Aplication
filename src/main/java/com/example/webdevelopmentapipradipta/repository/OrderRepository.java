package com.example.webdevelopmentapipradipta.repository;

import com.example.webdevelopmentapipradipta.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
