package com.mobin.ecommerce.payment;

import com.mobin.ecommerce.customer.CustomerResponse;
import com.mobin.ecommerce.order.PaymentMethod;

import java.math.BigDecimal;

public record PaymentRequest(
        BigDecimal amount,
        PaymentMethod paymentMethod,
        Integer orderId,
        String orderReference,
        CustomerResponse customer
) {
}
