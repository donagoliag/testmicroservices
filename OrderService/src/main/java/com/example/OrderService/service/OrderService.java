package com.example.OrderService.service;

import com.example.OrderService.entity.Order;
import com.example.OrderService.repository.OrderRepo;
import com.example.OrderService.response.OrderResponse;
import com.example.OrderService.response.ProductResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private RestTemplate restTemplate;

    public OrderResponse getOrderById(int id) {
        // 1. Récupérer la commande depuis la base de données
        Optional<Order> order = orderRepo.findById(id);

        if (order.isPresent()) {
            Order o = order.get();

            // 2. Appeler Product-Service pour obtenir les détails du produit
            ProductResponse productResponse = restTemplate.getForObject(
                    "http://localhost:8080/product-service/products/{productId}",
                    ProductResponse.class,
                    o.getProductId()
            );

            // 3. Construire la réponse complète
            OrderResponse response = new OrderResponse();
            response.setOrderId(o.getId());
            response.setQuantity(o.getQuantity());
            response.setProductDetails(productResponse);

            return response;
        }

        return null;
    }
}