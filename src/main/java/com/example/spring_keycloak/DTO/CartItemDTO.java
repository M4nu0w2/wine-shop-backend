package com.example.spring_keycloak.DTO;

import com.example.spring_keycloak.Entity.Product;
import lombok.Data;

@Data
public class CartItemDTO {
    private String id;


    private String cartId;
    private Product product;
    private int quantity;

    private String createdAt;

}
