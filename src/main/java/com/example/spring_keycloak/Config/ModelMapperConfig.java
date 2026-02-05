package com.example.spring_keycloak.Config;

import com.example.spring_keycloak.Entity.Product;
import com.example.spring_keycloak.DTO.ProductDTO;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        // Ignora ID, createdAt e version durante il mapping da DTO a Entity
        modelMapper.typeMap(ProductDTO.class, Product.class)
                .addMappings(mapper -> {
                    mapper.skip(Product::setId);
                    mapper.skip(Product::setCreatedAt);
                    mapper.skip(Product::setUpdatedAt); // opzionale, lo gestisci manualmente
                    mapper.skip(Product::setVersion);   // se usi @Version per ottimistic locking
                });

        return modelMapper;
    }
}
