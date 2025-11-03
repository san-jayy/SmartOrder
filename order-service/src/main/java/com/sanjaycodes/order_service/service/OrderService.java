package com.sanjaycodes.order_service.service;

import com.sanjaycodes.order_service.Entity.Order;
import com.sanjaycodes.order_service.dto.OrderResponseTemplate;
import com.sanjaycodes.order_service.dto.Payment;
import com.sanjaycodes.order_service.dto.ProductStockResponseTemplate;
import com.sanjaycodes.order_service.exceptions.ProductOutOfStockException;
import com.sanjaycodes.order_service.repository.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class OrderService {

    private String productServicebaseUrl="http://PRODUCT-SERVICE/products";

    private String paymentServiceUrl="http://PAYMENT-SERVICE/payment";

    @Autowired
    OrderRepository orderRepository;
    @Autowired
    RestTemplate restTemplate;

    public Optional<OrderResponseTemplate> saveOrder(Order order) throws ProductOutOfStockException {
        log.info("[OrderService] Received order request, for order number: {}", order.getOrderNumber());
        String productServiceUrl = productServicebaseUrl+"/check-stock/" + order.getProductId();
        log.info("[OrderService] Checking product stock for product ID: {}", order.getProductId());
        ProductStockResponseTemplate stockResponse = restTemplate.getForObject(productServiceUrl, ProductStockResponseTemplate.class);
        int stock = stockResponse.getQuantity();
        if (stock < order.getQuantity()) {
            return  Optional.empty();
        } else {
            log.info("[OrderService] Stock exist saving Order, Order No : {}", order.getOrderNumber());
            order.setOrderDate(LocalDateTime.now());
            Order responseOrder = orderRepository.save(order);
            log.info("[OrderService]  order saved Updating stock for for Product Id: {}", order.getProductId());
            String updateStockUrl = productServicebaseUrl+"/update-stock/"+order.getProductId()+"?quantity="+order.getQuantity();
            restTemplate.put(updateStockUrl,null);

            //payments
            log.info("[OrderService] Initialing Payment for order number and amount: {} {}", order.getOrderNumber(), order.getPrice());
            Payment payment = new Payment();
            payment.setOrderId(order.getId());
            payment.setAmount(order.getPrice());
            Payment responsePayment = restTemplate.postForObject(paymentServiceUrl,payment, Payment.class);

            if(responsePayment.getStatus().equals("SUCCESS")){
                log.info("[OrderService] Order Complete Payment success: payment id: {} amount: {}",responsePayment.getId(),responsePayment.getAmount());
                responseOrder.setStatus("COMPLETED");
                orderRepository.save(responseOrder);
            }else{
                log.info("[OrderService] Payment Failed for payment id {}",responsePayment.getId());
                responseOrder.setStatus("FAILED");
                orderRepository.save(responseOrder);
            }

            OrderResponseTemplate responseTemplate = new OrderResponseTemplate();
            responseTemplate.setOrder(responseOrder);
            responseTemplate.setPayment(responsePayment);
            return Optional.of(responseTemplate);
        }
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        return  orderRepository.findById(id);
    }


}
