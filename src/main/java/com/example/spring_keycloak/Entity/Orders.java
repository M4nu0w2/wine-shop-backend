package com.example.spring_keycloak.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name="orders")
@Data

public class Orders {

    @Id
    private String id;

    private String userId;
    private String status;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;


}
