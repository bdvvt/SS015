package com.example.ss0015.models.repositories;

import com.example.ss0015.models.entities.Product;
import com.example.ss0015.models.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProductRepository extends JpaRepository<Product,Long> {
}
