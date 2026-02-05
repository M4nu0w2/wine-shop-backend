package com.example.spring_keycloak.Service;

import com.example.spring_keycloak.DTO.OrdersDTO;
import com.example.spring_keycloak.Entity.Orders;
import com.example.spring_keycloak.Repository.OrderRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderService {

@Autowired
private ModelMapper modelMapper;

@Autowired
private OrderRepository orderRepository;



    public List<OrdersDTO> getAll() {
        List<Orders> orders = orderRepository.findAll();

        return orders.stream()
                .map(order -> modelMapper.map(order, OrdersDTO.class))
                .collect(Collectors.toList());
    }

    public Orders createOrder(String userId, BigDecimal totalAmount) {

        Orders order = new Orders();

        order.setId(UUID.randomUUID().toString());
        order.setCreatedAt(LocalDateTime.now());
        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setStatus("CREATED");

        return orderRepository.save(order);
    }


}
