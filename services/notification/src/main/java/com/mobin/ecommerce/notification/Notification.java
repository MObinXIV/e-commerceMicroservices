package com.mobin.ecommerce.notification;

import com.mobin.ecommerce.kafka.order.OrderConfirmation;
import com.mobin.ecommerce.kafka.payment.PaymentConfirmation;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document
public class Notification {

    @Id
    private String id;
    private NotificationType type;
    private LocalDateTime notificationDate;
    private OrderConfirmation orderConfirmation;
    private PaymentConfirmation paymentConfirmation;

    public Notification() {}

    public Notification(String id, NotificationType type, LocalDateTime notificationDate,
                        OrderConfirmation orderConfirmation, PaymentConfirmation paymentConfirmation) {
        this.id = id;
        this.type = type;
        this.notificationDate = notificationDate;
        this.orderConfirmation = orderConfirmation;
        this.paymentConfirmation = paymentConfirmation;
    }

    public String getId() { return id; }
    public NotificationType getType() { return type; }
    public LocalDateTime getNotificationDate() { return notificationDate; }
    public OrderConfirmation getOrderConfirmation() { return orderConfirmation; }
    public PaymentConfirmation getPaymentConfirmation() { return paymentConfirmation; }
    public void setId(String id) { this.id = id; }
    public void setType(NotificationType type) { this.type = type; }
    public void setNotificationDate(LocalDateTime notificationDate) { this.notificationDate = notificationDate; }
    public void setOrderConfirmation(OrderConfirmation orderConfirmation) { this.orderConfirmation = orderConfirmation; }
    public void setPaymentConfirmation(PaymentConfirmation paymentConfirmation) { this.paymentConfirmation = paymentConfirmation; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String id;
        private NotificationType type;
        private LocalDateTime notificationDate;
        private OrderConfirmation orderConfirmation;
        private PaymentConfirmation paymentConfirmation;

        public Builder id(String id) { this.id = id; return this; }
        public Builder type(NotificationType type) { this.type = type; return this; }
        public Builder notificationDate(LocalDateTime notificationDate) { this.notificationDate = notificationDate; return this; }
        public Builder orderConfirmation(OrderConfirmation orderConfirmation) { this.orderConfirmation = orderConfirmation; return this; }
        public Builder paymentConfirmation(PaymentConfirmation paymentConfirmation) { this.paymentConfirmation = paymentConfirmation; return this; }
        public Notification build() {
            return new Notification(id, type, notificationDate, orderConfirmation, paymentConfirmation);
        }
    }
}
