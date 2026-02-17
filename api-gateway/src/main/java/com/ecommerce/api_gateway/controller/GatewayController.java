package com.ecommerce.api_gateway.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
public class GatewayController {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String AUTH_SERVICE = "http://localhost:5001";
    private final String PRODUCT_SERVICE = "http://localhost:5002";

    @GetMapping("/products")
    public ResponseEntity<?> getProducts(HttpServletRequest request) {
        return ResponseEntity.ok(
                restTemplate.getForObject(PRODUCT_SERVICE + "/products", String.class)
        );
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id, HttpServletRequest request) {

        String role = (String) request.getAttribute("userRole");

        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(403).body("Only ADMIN can delete products");
        }

        restTemplate.delete(PRODUCT_SERVICE + "/products/" + id);
        return ResponseEntity.ok("Product deleted successfully");
    }

    // You can add POST, PUT methods similarly with role checks if needed
}
