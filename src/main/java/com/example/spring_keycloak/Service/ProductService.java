package com.example.spring_keycloak.Service;

import com.example.spring_keycloak.DTO.ProductDTO;
import com.example.spring_keycloak.Entity.Product;
import com.example.spring_keycloak.Repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProductService {


    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private ProductRepository productRepository;

    public List<ProductDTO> getAll() {
        List<Product> products = productRepository.findAll();

        return products.stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    public ProductDTO saveProduct(ProductDTO dto) {

        Product product;

        if (dto.getId() != null) {
            product = productRepository.findById(dto.getId())
                    .orElseThrow(() -> new RuntimeException("Prodotto non trovato"));
        } else {

            product = new Product();
            product.setId(UUID.randomUUID().toString()); // SOLO QUI
            product.setCreatedAt(LocalDateTime.now());

        }

        modelMapper.map(dto, product);
        product.setUpdatedAt(LocalDateTime.now());

        Product saved = productRepository.save(product);

        return modelMapper.map(saved, ProductDTO.class);
    }

    public void deleteProduct(String id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prodotto non trovato"));

        productRepository.delete(product);
    }



}


