package com.mobin.ecommerce.orderline;

import com.mobin.ecommerce.order.Order;
import jakarta.persistence.*;

@Entity
public class OrderLine {

    @Id
    @GeneratedValue
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
    private Integer productId;
    private double quantity;

    public OrderLine() {}

    public OrderLine(Integer id, Order order, Integer productId, double quantity) {
        this.id = id;
        this.order = order;
        this.productId = productId;
        this.quantity = quantity;
    }

    public Integer getId() { return id; }
    public Order getOrder() { return order; }
    public Integer getProductId() { return productId; }
    public double getQuantity() { return quantity; }
    public void setId(Integer id) { this.id = id; }
    public void setOrder(Order order) { this.order = order; }
    public void setProductId(Integer productId) { this.productId = productId; }
    public void setQuantity(double quantity) { this.quantity = quantity; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Integer id;
        private Order order;
        private Integer productId;
        private double quantity;

        public Builder id(Integer id) { this.id = id; return this; }
        public Builder order(Order order) { this.order = order; return this; }
        public Builder productId(Integer productId) { this.productId = productId; return this; }
        public Builder quantity(double quantity) { this.quantity = quantity; return this; }
        public OrderLine build() { return new OrderLine(id, order, productId, quantity); }
    }
}
