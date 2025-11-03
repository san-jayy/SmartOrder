package com.sanjaycodes.order_service.dto;

public class ProductStockResponseTemplate {
    int quantity;

    public ProductStockResponseTemplate() {
    }

    public ProductStockResponseTemplate(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
