package com.example.ProductService.controller;

import com.example.ProductService.response.ProductResponse;
import com.example.ProductService.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @Autowired
    private ProductService ProductService;

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable("id") int id) {
        ProductResponse product = ProductService.getProductById(id);
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }
}