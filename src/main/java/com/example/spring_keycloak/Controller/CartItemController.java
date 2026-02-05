package com.example.spring_keycloak.Controller;

import com.example.spring_keycloak.DTO.CartItemDTO;
import com.example.spring_keycloak.DTO.ProductDTO;
import com.example.spring_keycloak.Entity.CartItem;
import com.example.spring_keycloak.Service.CartItemService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/cartitems")
@CrossOrigin(origins = "http://localhost:4200")
public class CartItemController {

    @Autowired
    private CartItemService cartItemService;
    @Autowired
    private ModelMapper modelMapper;

    @PutMapping
    public CartItem updateQuantity( @RequestBody CartItemDTO dto){
        return cartItemService.updateQuantity(dto.getProduct().getId(),dto.getQuantity());
    }
    @PostMapping
    public ResponseEntity<CartItemDTO> addToCart(
            @AuthenticationPrincipal Jwt jwt,
            @RequestBody CartItemDTO dto) {

        String userId = jwt.getSubject();
        CartItem savedItem = cartItemService.addToCart(userId, dto);

        CartItemDTO responseDto = modelMapper.map(savedItem, CartItemDTO.class);

        return ResponseEntity.ok(responseDto);
    }
    @GetMapping
    public List<CartItemDTO> getProduct(Authentication authentication) {
        Jwt jwt = (Jwt) authentication.getPrincipal();
        String userId = null;
        if (jwt != null) {
            userId = jwt.getSubject();
        }
        return cartItemService.getProdotti(userId);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String id) {
        cartItemService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }




}
