package com.example.ProductService.service;

import com.example.ProductService.entity.Product;
import com.example.ProductService.repository.ProductRepo;
import com.example.ProductService.response.ProductResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public ProductResponse getProductById(int id) {
        Optional<Product> product = productRepo.findById(id);

        if (product.isPresent()) {
            Product p = product.get();
            ProductResponse response = new ProductResponse();
            response.setId(p.getId());
            response.setName(p.getName());
            response.setPrice(p.getPrice());
            return response;
        }

        return null;
    }
}