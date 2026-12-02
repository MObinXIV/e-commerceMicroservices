package com.mobin.ecommerce.order;

import com.mobin.ecommerce.orderline.OrderLine;
import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static jakarta.persistence.EnumType.STRING;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "customer_order")
public class Order {

    @Id
    @GeneratedValue
    private Integer id;
    private String reference;
    private BigDecimal totalAmount;
    @Enumerated(STRING)
    private PaymentMethod paymentMethod;
    private String customerId;
    @OneToMany(mappedBy = "order")
    private List<OrderLine> orderLines;
    @CreatedDate
    @Column(updatable = false, insertable = false)
    private LocalDateTime createdAt;
    @LastModifiedDate
    @Column(insertable = false)
    private LocalDateTime lastModifiedDate;

    public Order() {}

    public Order(Integer id, String reference, BigDecimal totalAmount, PaymentMethod paymentMethod, String customerId) {
        this.id = id;
        this.reference = reference;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.customerId = customerId;
    }

    public Integer getId() { return id; }
    public String getReference() { return reference; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public String getCustomerId() { return customerId; }
    public List<OrderLine> getOrderLines() { return orderLines; }
    public void setId(Integer id) { this.id = id; }
    public void setReference(String reference) { this.reference = reference; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Integer id;
        private String reference;
        private BigDecimal totalAmount;
        private PaymentMethod paymentMethod;
        private String customerId;

        public Builder id(Integer id) { this.id = id; return this; }
        public Builder reference(String reference) { this.reference = reference; return this; }
        public Builder totalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; return this; }
        public Builder paymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; return this; }
        public Builder customerId(String customerId) { this.customerId = customerId; return this; }
        public Order build() { return new Order(id, reference, totalAmount, paymentMethod, customerId); }
    }
}
