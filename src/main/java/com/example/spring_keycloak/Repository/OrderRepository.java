package com.example.spring_keycloak.Repository;

import com.example.spring_keycloak.Entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Orders, String> {
}
