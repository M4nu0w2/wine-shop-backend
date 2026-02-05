package com.example.spring_keycloak.Service;

import com.example.spring_keycloak.DTO.CartDTO;
import com.example.spring_keycloak.DTO.CartItemDTO;
import com.example.spring_keycloak.DTO.ProductDTO;
import com.example.spring_keycloak.Entity.Cart;
import com.example.spring_keycloak.Entity.CartItem;
import com.example.spring_keycloak.Entity.Product;
import com.example.spring_keycloak.Repository.CartItemRepository;
import com.example.spring_keycloak.Repository.CartRepository;
import com.example.spring_keycloak.Repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CartItemService {
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    public List<CartItemDTO> getAll() {
        List<CartItem> cartItems = cartItemRepository.findAll();

        return cartItems.stream()
                .map(cartItem -> modelMapper.map(cartItem, CartItemDTO.class))
                .collect(Collectors.toList());
    }

    public List<CartItemDTO> getProdotti(String userId) {

        Cart cart = cartRepository.findCartByUserId(userId);

        List<CartItem> cartItems =
                cartItemRepository.findAllByCartId(cart.getId());

        return cartItems.stream()
                .map(item -> {

                    Product product = productRepository
                            .findById(item.getProductId())
                            .orElseThrow();

                    CartItemDTO dto = new CartItemDTO();
                    dto.setProduct(product);
                    dto.setQuantity(item.getQuantity());

                    return dto;
                })
                .collect(Collectors.toList());
    }


    public CartItem addToCart(String userId, CartItemDTO dto) {
        // Trovo il carrello dell’utente
        Cart cart = cartRepository.findCartByUserId(userId);

        // Se non esiste, lo creo
        if (cart == null) {
            cart = new Cart();
            cart.setId(UUID.randomUUID().toString());
            cart.setUserId(userId);
            cart = cartRepository.save(cart);
        }

        // Controllo se il product è già presente nel carrello
        CartItem existingCartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), dto.getProduct().getId());

        if (existingCartItem != null) {
            // Se esiste, incremento la quantità
            existingCartItem.setQuantity(existingCartItem.getQuantity() + dto.getQuantity());
            return cartItemRepository.save(existingCartItem);
        } else {
            // Se non esiste, creo un nuovo CartItem
            CartItem cartItem = new CartItem();
            modelMapper.map(dto, cartItem);

            cartItem.setCartId(cart.getId());
            cartItem.setId(UUID.randomUUID().toString());

            return cartItemRepository.save(cartItem);
        }
    }
    public void deleteProduct(String id) {
        CartItem cartItem = cartItemRepository.findByProductId(id);

        cartItemRepository.delete(cartItem);
    }
    public CartItem updateQuantity(String id, int quantity){
        CartItem cartItem= cartItemRepository.findByProductId(id);

        cartItem.setQuantity(quantity);
        return cartItemRepository.save(cartItem);

    }


}



