package com.example.spring_keycloak.DTO;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class CartDTO {
    private String id;
    @Column(name = "userId")
    private String userId;
    private String status;
    private String createdAt;
    private String updatedAt;
}
