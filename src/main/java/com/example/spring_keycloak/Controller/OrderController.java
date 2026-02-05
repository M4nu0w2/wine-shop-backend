package com.example.spring_keycloak.Controller;

import com.example.spring_keycloak.DTO.OrdersDTO;
import com.example.spring_keycloak.Entity.Orders;
import com.example.spring_keycloak.Service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.modelmapper.ModelMapper;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:4200")
public class OrderController {
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private OrderService orderService;
    @GetMapping
    public List<OrdersDTO> getAllOrder(){
        return orderService.getAll();
    }

    @PostMapping
    public ResponseEntity<Orders> createOrder(@AuthenticationPrincipal Jwt jwt,
    @RequestBody BigDecimal totalAmount) {

        String userId = jwt.getSubject();

        Orders order = orderService.createOrder(userId, totalAmount);

        return ResponseEntity.ok(order);
    }

}


