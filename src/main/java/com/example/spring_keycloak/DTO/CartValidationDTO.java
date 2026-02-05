package com.example.spring_keycloak.DTO;

import lombok.Data;

@Data
public class CartValidationDTO {

    private String productId;
    private int quantity;
    private long totalAmount;


}
