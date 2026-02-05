package com.example.spring_keycloak.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Entity
@Table(name="cart_item")
@Data
public class CartItem {
    @Id
    private String id;


    private String cartId;
    private String productId;
    private int quantity;
    private String createdAt;


}
