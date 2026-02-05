package com.example.spring_keycloak.DTO;

import lombok.Data;

@Data
public class OrderItemDTO {
    private String id;

    private String orderId;
    private String productId;
    private int quantity;
    private int unitPrice;
    private int totalPrice;
}
