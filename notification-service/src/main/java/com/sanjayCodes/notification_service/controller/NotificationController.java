package com.sanjayCodes.notification_service.controller;

import com.sanjayCodes.notification_service.entity.PaymentEvent;
import com.sanjayCodes.notification_service.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/notifications")
@RestController
public class NotificationController {

    @Autowired
    NotificationService notificationService;

    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }
    @GetMapping
    public ResponseEntity<List<PaymentEvent>> getAllPaymentEvents(){
        List<PaymentEvent> payments = notificationService.getNotifications();
        if(payments!=null){
            return new ResponseEntity<>(payments,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
