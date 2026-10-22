package com.mobin.ecommerce.email;

import lombok.Getter;

public enum EmailTemplates {
    PAYMENT_CONFIRMATION("payment-confirmation.html","payment successfully processed"),
    ORDER_CONFIRMATION("order-confirmation.html","payment confirmation")
   ;
    @Getter
    private final String template;
    @Getter private final String subject;
    EmailTemplates(String template, String subject) {
        this.template = template;
        this.subject = subject;
    }
    }
