package com.example.spring_keycloak.Controller;

import com.example.spring_keycloak.DTO.CartValidationDTO;
import com.example.spring_keycloak.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:4200")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/validate")
    public ResponseEntity<Void> validateCart(@RequestBody List<CartValidationDTO> dto){
        cartService.validateCart(dto);
        return ResponseEntity.ok().build();


    }
    @DeleteMapping("/clear")
    public ResponseEntity<Void> clearCart(@AuthenticationPrincipal Jwt jwt){
        String userId= jwt.getSubject();
        cartService.clearCart(userId);
        return ResponseEntity.ok().build();
    }
}
