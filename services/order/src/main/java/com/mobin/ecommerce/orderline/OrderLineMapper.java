package com.mobin.ecommerce.orderline;

import com.mobin.ecommerce.order.Order;
import com.mobin.ecommerce.order.OrderLineRequest;
import com.mobin.ecommerce.order.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderLineMapper {

    private final OrderRepository orderRepository;

    public OrderLineMapper(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderLine toOrderLine(OrderLineRequest request) {
        Order order = orderRepository.findById(request.orderId())
                .orElseThrow(() -> new RuntimeException("Order not found: " + request.orderId()));
        return OrderLine.builder()
                .id(request.id())
                .quantity(request.quantity())
                .order(order)
                .productId(request.productId())
                .build();
    }

    public OrderLineResponse toOrderLineResponse(OrderLine orderLine) {
        return new OrderLineResponse(orderLine.getId(), orderLine.getQuantity());
    }
}
