package com.example.spring_keycloak.Repository;
import com.example.spring_keycloak.DTO.CartItemDTO;
import com.example.spring_keycloak.Entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, String> {

    @Query("SELECT ci.productId FROM CartItem ci WHERE ci.cartId = :cartId")
    List<String> findAllProductIdsByCartId(@Param("cartId") String cartId);

    CartItem findByCartIdAndProductId(String cartId, String productId);
    List<CartItem> findAllByCartId(String cartId);
    void deleteByCartId(String cartId);
    CartItem findByProductId(String id);
}
