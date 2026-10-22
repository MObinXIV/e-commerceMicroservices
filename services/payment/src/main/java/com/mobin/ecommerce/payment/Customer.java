package com.mobin.ecommerce.payment;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;

@Validated
public record Customer(
        String id,
        @NotNull(message = "Firstname can't be null")
        String firstName,
        @NotNull(message = "Lastname can't be null")
        String lastName,
        @NotNull(message = "Email can't be null")
        @Email(message = "The customer email is not correctly formated")
        String email
) {
}
