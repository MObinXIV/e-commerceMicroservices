package com.mobin.ecommerce.orderline;

import com.mobin.ecommerce.order.Order;
import com.mobin.ecommerce.order.OrderLineRequest;
import org.springframework.stereotype.Service;

@Service
public class OrderLineMapper {
    public OrderLine toOrderLine(OrderLineRequest request) {
        return
                OrderLine
                        .builder()
                        .id(request.id())
                        .quantity(request.quantity())
                        .order(
                                Order.builder().id(request.id()).build( )
                        )
                        .productId(request.productId())
                        .build();
    }

    public OrderLineResponse toOrderLineResponse(OrderLine orderLine) {
        return new OrderLineResponse(orderLine.getId(), orderLine.getQuantity());
    }
}
