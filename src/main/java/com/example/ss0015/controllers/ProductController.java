package com.example.ss0015.controllers;

import com.example.ss0015.models.dto.req.ProductReq;
import com.example.ss0015.models.dto.req.UserReq;
import com.example.ss0015.models.dto.wrapper.ApiResponse;
import com.example.ss0015.models.services.IProductService;
import com.example.ss0015.models.services.IUserService;
import com.example.ss0015.security.principal.CustomUserDetails;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final IProductService productService;

    @PostMapping
    public ResponseEntity<?> addNewProduct(@Valid @ModelAttribute ProductReq req) {
        log.info("Received request to add new product: {}", req);
        return ResponseEntity.status(201).body(
                ApiResponse.builder()
                        .message("Add New Product Successfully")
                        .code(201)
                        .data(productService.createProduct(req))
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id, @Valid @ModelAttribute ProductReq req){
        log.info("Updating product with ID: {}", id);
        return ResponseEntity.status(200).body(
                ApiResponse.builder()
                        .message("Updated Product Successfully")
                        .code(200)
                        .data(productService.updateProduct(id,req))
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        log.info("Fetching products with ID: {}", id);
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .message("Get Product Successfully")
                        .code(200)
                        .data(productService.findById(id))
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> dropout(@PathVariable Long id){
        log.info("Deleted product with ID: {}", id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
                ApiResponse.builder()
                        .message("Deleted Product Successfully")
                        .code(204)
                        .data(null)
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<?> findAll() {
        log.info("Fetching all products");
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .message("Get Product Successfully")
                        .code(200)
                        .data(productService.findAll())
                        .build()
        );
    }
}
