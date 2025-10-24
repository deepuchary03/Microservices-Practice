package com.example.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class ProductController {

    // returns the in-memory product list (single source of truth for this controller)
    private List<Map<String, Object>> productList() {
        return List.of(
                Map.of("id", 1, "name", "Widget", "price", 9.99),
                Map.of("id", 2, "name", "Gadget", "price", 14.99),
                Map.of("id", 3, "name", "Thingamajig", "price", 19.99)
        );
    }

    // list all products (existing route)
    @GetMapping("/products")
    public ResponseEntity<List<Map<String, Object>>> list() {
        return ResponseEntity.ok(productList());
    }

    // alternative route that returns all products
    @GetMapping("/product/all")
    public ResponseEntity<List<Map<String, Object>>> all() {
        return ResponseEntity.ok(productList());
    }

    // single product by id (matches the URL you gave)
    @GetMapping("/product/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable("id") int id) {
        for (Map<String, Object> p : productList()) {
            Object val = p.get("id");
            if (val instanceof Number && ((Number) val).intValue() == id) {
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "product not found"));
    }

}
