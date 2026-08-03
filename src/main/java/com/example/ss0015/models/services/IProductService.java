package com.example.ss0015.models.services;

import com.example.ss0015.models.dto.req.ProductReq;
import com.example.ss0015.models.entities.Product;
import com.example.ss0015.models.entities.User;

import java.util.List;

public interface IProductService {
    Product createProduct(ProductReq req);
    Product updateProduct(Long id, ProductReq req);
    Product findById(Long id);
    List<Product> findAll();
    void deleteProduct(Long id);
}
