package com.mobin.ecommerce.kafka;

import com.mobin.ecommerce.customer.CustomerResponse;
import com.mobin.ecommerce.order.PaymentMethod;
import com.mobin.ecommerce.product.PurchaseResponse;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String orderReference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        CustomerResponse customer,
        List<PurchaseResponse> products
) {
}
