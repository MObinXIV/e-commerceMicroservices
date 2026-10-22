package com.mobin.ecommerce.product;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductRequest(
         Integer id,
         @NotNull(message = "product name is required")
         String name,
         @NotNull(message = "product description is required")
         String description,
         @Positive(message = "available quantity can't be a negative number")
         double availableQuantity,
         @Positive(message = "price can't be a negative number")
         BigDecimal price,
         @NotNull(message = "price category is required")
         Integer categoryId

) {
}
