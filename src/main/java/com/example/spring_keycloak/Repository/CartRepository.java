package com.example.spring_keycloak.Repository;

import com.example.spring_keycloak.Entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart,String> {

    public Cart findCartByUserId(String userId);
}
