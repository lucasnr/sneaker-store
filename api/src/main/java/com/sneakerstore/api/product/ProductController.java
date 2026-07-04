package com.sneakerstore.api.product;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private static final List<Product> PRODUCTS = List.of(
            new Product(1L, "Ultraboost 22", "adidas", "sneakers", new BigDecimal("189.99"),
                    "https://images.unsplash.com/photo-1691067951700-138ca8f4841f?auto=format&fit=crop&w=400&h=400&q=80"),
            new Product(2L, "Air Max 90", "nike", "sneakers", new BigDecimal("139.99"),
                    "https://images.unsplash.com/photo-1600185365483-26d7a4cc7519?auto=format&fit=crop&w=400&h=400&q=80"),
            new Product(3L, "RS-X", "puma", "sneakers", new BigDecimal("109.99"),
                    "https://images.unsplash.com/photo-1608231387042-66d1773070a5?auto=format&fit=crop&w=400&h=400&q=80"),
            new Product(4L, "Tiro Track Jacket", "adidas", "outfit", new BigDecimal("74.99"),
                    "https://images.unsplash.com/photo-1643622782660-30dedcd8d75a?auto=format&fit=crop&w=400&h=400&q=80"),
            new Product(5L, "Sportswear Tech Fleece Hoodie", "nike", "outfit", new BigDecimal("119.99"),
                    "https://images.unsplash.com/photo-1586791400644-b04429f7d808?auto=format&fit=crop&w=400&h=400&q=80"),
            new Product(6L, "Essentials Track Pants", "puma", "outfit", new BigDecimal("64.99"),
                    "https://images.unsplash.com/photo-1540254597053-3901b858d40f?auto=format&fit=crop&w=400&h=400&q=80")
    );

    @GetMapping("/api/products")
    public List<Product> getProducts() {
        return PRODUCTS;
    }
}
