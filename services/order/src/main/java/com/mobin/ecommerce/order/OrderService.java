package com.mobin.ecommerce.order;

import com.mobin.ecommerce.customer.CustomerClient;
import com.mobin.ecommerce.exception.BusinessException;
import com.mobin.ecommerce.kafka.OrderConfirmation;
import com.mobin.ecommerce.kafka.OrderProducer;
import com.mobin.ecommerce.orderline.OrderLineService;
import com.mobin.ecommerce.payment.PaymentClient;
import com.mobin.ecommerce.payment.PaymentRequest;
import com.mobin.ecommerce.product.ProductClient;
import com.mobin.ecommerce.product.PurchaseRequest;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;
    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final OrderMapper mapper;
    private final OrderLineService orderLineService;
    private final OrderProducer orderProducer;
    private final PaymentClient paymentClient;
    public Integer createOrder(OrderRequest request) {
        // check the customer -> using openFeign
        var customer = this.customerClient.findCustomerById(request.customerId())
                .orElseThrow(() -> new BusinessException("Cannot create order customer is not exist with the provided Id"));
        // purchase the product --> product-ms (RestTemplate)
        var purchasedProducts= this.productClient.purchaseProducts(request.products()); // purchase the list of products from the product microservice
        // persist order
        var order = this.repository.save(mapper.toOrder(request));
        // persist order lines
        for(PurchaseRequest purchaseRequest : request.products()){
            orderLineService.saveOrderLine(
                    new OrderLineRequest(
                            null,
                            order.getId(),
                            purchaseRequest.productId(),
                            purchaseRequest.quantity()
                    )
            );
        }
        // start payment process
        var paymentRequest = new PaymentRequest(
                request.amount(),
                request.paymentMethod(),
                order.getId(),
                order.getReference(),
                customer
        );
        paymentClient.requestOrderPayment(paymentRequest);
        // send order confirmation -> notification ms(kafka)
        orderProducer.sendOrderConfirmation(
                new OrderConfirmation(
                        request.reference(),
                        request.amount(),
                        request.paymentMethod(),
                        customer,
                        purchasedProducts
                )
        );

        return order.getId();
    }

    public List<OrderResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toOrderResponse)
                .collect(Collectors.toList());
    }

    public OrderResponse findById(Integer orderId) {

        return repository.findById(orderId)
                .map(mapper::toOrderResponse)
                .orElseThrow(() -> new EntityNotFoundException("Cannot find order with id " + orderId));
    }
}
