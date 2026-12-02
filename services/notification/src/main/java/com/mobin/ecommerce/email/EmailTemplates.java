package com.mobin.ecommerce.email;

public enum EmailTemplates {

    PAYMENT_CONFIRMATION("payment-confirmation.html", "payment successfully processed"),
    ORDER_CONFIRMATION("order-confirmation.html", "payment confirmation");

    private final String template;
    private final String subject;

    EmailTemplates(String template, String subject) {
        this.template = template;
        this.subject = subject;
    }

    public String getTemplate() { return template; }
    public String getSubject() { return subject; }
}
