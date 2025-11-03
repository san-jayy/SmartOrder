package com.sanjayCodes.notification_service.dto;

public class PaymentEventVO {
    private Long paymentId;
    private Long orderId;
    private String status;
    private Double amount;

    // getters, setters, constructors
    public PaymentEventVO(Long paymentId, Long orderId, String status, Double amount) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.status = status;
        this.amount = amount;
    }

    public PaymentEventVO() {
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
