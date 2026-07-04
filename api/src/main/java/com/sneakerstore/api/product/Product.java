package com.sneakerstore.api.product;

import java.math.BigDecimal;

public record Product(
        Long id,
        String name,
        String brand,
        String category,
        BigDecimal price,
        String imageUrl
) {
}
