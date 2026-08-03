package com.example.ss0015.models.services.impl;

import com.example.ss0015.exceptions.NotFoundException;
import com.example.ss0015.models.dto.req.ProductReq;
import com.example.ss0015.models.entities.Product;
import com.example.ss0015.models.entities.User;
import com.example.ss0015.models.repositories.IProductRepository;
import com.example.ss0015.models.services.IProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {
    private final IProductRepository productRepository;

    @Override
    public Product createProduct(ProductReq req) {
        log.info("Creating new product: {}", req.getName());
        Product product = Product.builder()
                .name(req.getName())
                .description(req.getDescription())
                .price(req.getPrice())
                .size(req.getSize())
                .toppings(req.getToppings())
                .build();
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        log.info("Deleting product record with ID: {}", id);
        Product product = productRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found id " + id));
        productRepository.delete(product);
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found id " + id));
    }

    @Override
    public Product updateProduct(Long id, ProductReq req) {
        log.info("Updating product with ID: {}", id);
        Product product = productRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found id " + id));
        product.setName(req.getName());
        product.setDescription(req.getDescription());
        product.getPrice();
        product.setPrice(req.getPrice());
        product.setSize(req.getSize());
        product.setToppings(req.getToppings());
        return productRepository.save(product);
    }
}
