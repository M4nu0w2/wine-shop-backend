package com.example.spring_keycloak.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "cart")
public class Cart {

    @Id
    private String id;

    @Column(name = "userId")
    private String userId;
    private String status;
    private String createdAt;
    private String updatedAt;

}
