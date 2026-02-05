package com.example.spring_keycloak.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="order_item")
@Data
public class OrderItem {

    @Id
    private String id;

    private String orderId;
    private String productId;
    private int quantity;
    private int unitPrice;
    private int totalPrice;

}
