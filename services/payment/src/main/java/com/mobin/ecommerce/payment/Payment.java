package com.mobin.ecommerce.payment;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static jakarta.persistence.EnumType.STRING;

@Entity
@EntityListeners(AuditingEntityListener.class)
public class Payment {

    @Id
    @GeneratedValue
    private Integer id;
    private BigDecimal amount;
    @Enumerated(STRING)
    private PaymentMethod paymentMethod;
    private Integer orderId;
    @CreatedDate
    @Column(updatable = false, insertable = false)
    private LocalDateTime createdAt;
    @LastModifiedDate
    @Column(insertable = false)
    private LocalDateTime lastModifiedDate;

    public Payment() {}

    public Payment(Integer id, BigDecimal amount, PaymentMethod paymentMethod, Integer orderId) {
        this.id = id;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.orderId = orderId;
    }

    public static Builder builder() { return new Builder(); }

    public Integer getId() { return id; }
    public BigDecimal getAmount() { return amount; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public Integer getOrderId() { return orderId; }
    public void setId(Integer id) { this.id = id; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }

    public static class Builder {
        private Integer id;
        private BigDecimal amount;
        private PaymentMethod paymentMethod;
        private Integer orderId;

        public Builder id(Integer id) { this.id = id; return this; }
        public Builder amount(BigDecimal amount) { this.amount = amount; return this; }
        public Builder paymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; return this; }
        public Builder orderId(Integer orderId) { this.orderId = orderId; return this; }
        public Payment build() { return new Payment(id, amount, paymentMethod, orderId); }
    }
}
