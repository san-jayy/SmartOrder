package com.sanjaycodes.order_service.dto;

import com.sanjaycodes.order_service.Entity.Order;

public class OrderResponseTemplate {

    private Order order;
    private Payment payment;

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }
}
