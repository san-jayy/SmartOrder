package com.sanjaycodes.order_service.controller;

import com.sanjaycodes.order_service.Entity.Order;
import com.sanjaycodes.order_service.dto.OrderResponseTemplate;
import com.sanjaycodes.order_service.exceptions.ProductOutOfStockException;
import com.sanjaycodes.order_service.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/orders")
public class MyOrderController {

    @Autowired
    OrderService orderService;

    @PostMapping
    public ResponseEntity<?> saveOrders(@RequestBody Order order) throws ProductOutOfStockException {
        Optional<OrderResponseTemplate> resOrder = orderService.saveOrder(order);
        if (resOrder.isPresent()) {
            return new ResponseEntity<>(resOrder.get(), HttpStatus.CREATED);
        } else if (resOrder.isEmpty()) {
            return new ResponseEntity<>("Product Out of Stock",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping
    public ResponseEntity<List<Order>> getOrders() {
        List<Order> ordersList = orderService.getAllOrders();
        if (ordersList != null) {
            return new ResponseEntity<>(ordersList, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable("id") Long id) {
        Optional<Order> responseOrder = orderService.getOrderById(id);
        if (responseOrder.isPresent()) {
            return new ResponseEntity<>(responseOrder.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
