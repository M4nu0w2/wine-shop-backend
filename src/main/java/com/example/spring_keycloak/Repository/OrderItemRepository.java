package com.example.spring_keycloak.Repository;

import com.example.spring_keycloak.Entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, String> {
}
