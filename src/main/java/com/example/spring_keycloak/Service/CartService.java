package com.example.spring_keycloak.Service;

import com.example.spring_keycloak.DTO.CartDTO;
import com.example.spring_keycloak.DTO.CartValidationDTO;
import com.example.spring_keycloak.DTO.ProductDTO;
import com.example.spring_keycloak.Entity.Cart;
import com.example.spring_keycloak.Entity.Product;
import com.example.spring_keycloak.Repository.CartItemRepository;
import com.example.spring_keycloak.Repository.CartRepository;
import com.example.spring_keycloak.Repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CartService {
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CartItemRepository cartItemRepository;


    @Transactional
    public void validateCart(List<CartValidationDTO> dto){
        for(CartValidationDTO item: dto){
            Product product=productRepository.findById(item.getProductId())
                    .orElseThrow(()-> new RuntimeException("Prodotto non trovato"));
            if (product.getStockQuantity()< item.getQuantity()){
                throw new RuntimeException("Prodotto "+ product.getName()+ " non disponibile in quantità richiesta");
            }
            product.setStockQuantity(product.getStockQuantity()- item.getQuantity());
            productRepository.save(product);

        }

    }


    public List<CartDTO> getAll() {
        List<Cart> carts = cartRepository.findAll();

        return carts.stream()
                .map(cart -> modelMapper.map(cart, CartDTO.class))
                .collect(Collectors.toList());
    }
    @Transactional
    public void clearCart(String userId){
        Cart cart= cartRepository.findCartByUserId(userId);
        cartItemRepository.deleteByCartId(cart.getId());
    }
    public String getCarrelloById(String id) {
        Cart carrello = cartRepository.findCartByUserId(id);

        return carrello.getId();


    }


}
