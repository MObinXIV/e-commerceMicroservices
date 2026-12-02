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
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final OrderMapper mapper;
    private final OrderLineService orderLineService;
    private final OrderProducer orderProducer;
    private final PaymentClient paymentClient;

    public OrderService(OrderRepository repository, CustomerClient customerClient,
                        ProductClient productClient, OrderMapper mapper,
                        OrderLineService orderLineService, OrderProducer orderProducer,
                        PaymentClient paymentClient) {
        this.repository = repository;
        this.customerClient = customerClient;
        this.productClient = productClient;
        this.mapper = mapper;
        this.orderLineService = orderLineService;
        this.orderProducer = orderProducer;
        this.paymentClient = paymentClient;
    }

    public Integer createOrder(OrderRequest request) {
        var customer = this.customerClient.findCustomerById(request.customerId())
                .orElseThrow(() -> new BusinessException("Cannot create order customer is not exist with the provided Id"));
        var purchasedProducts = this.productClient.purchaseProducts(request.products());
        var order = this.repository.save(mapper.toOrder(request));
        for (PurchaseRequest purchaseRequest : request.products()) {
            orderLineService.saveOrderLine(
                    new OrderLineRequest(null, order.getId(), purchaseRequest.productId(), purchaseRequest.quantity())
            );
        }
        var paymentRequest = new PaymentRequest(
                request.amount(), request.paymentMethod(), order.getId(), order.getReference(), customer
        );
        paymentClient.requestOrderPayment(paymentRequest);
        orderProducer.sendOrderConfirmation(
                new OrderConfirmation(
                        request.reference(), request.amount(), request.paymentMethod(), customer, purchasedProducts
                )
        );
        return order.getId();
    }

    public List<OrderResponse> findAll() {
        return repository.findAll().stream().map(mapper::toOrderResponse).collect(Collectors.toList());
    }

    public OrderResponse findById(Integer orderId) {
        return repository.findById(orderId)
                .map(mapper::toOrderResponse)
                .orElseThrow(() -> new EntityNotFoundException("Cannot find order with id " + orderId));
    }
}
