package com.example.spring_keycloak.DTO;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ProductDTO {

    private String id;

    private String name;
    private String description;
    private int price;
    private int stockQuantity;
    private long version;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String imageUrl;


}
