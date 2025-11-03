package com.sanjayCodes.notification_service.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sanjayCodes.notification_service.dto.PaymentEventVO;
import com.sanjayCodes.notification_service.entity.PaymentEvent;
import com.sanjayCodes.notification_service.service.NotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class KafkaConfig {

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    NotificationService notificationService;



    @KafkaListener(topics = "payment-events" ,groupId = "notification-group")
    public void listenPaymentUpdates(String message){
        try{
            log.info("Received Message : {}",message);
            PaymentEventVO paymentEvent = objectMapper.readValue(message, PaymentEventVO.class);

            log.info("Received Payment Notification. payment Id:{} amount {}",paymentEvent.getPaymentId(),paymentEvent.getAmount());
            PaymentEvent payment = new PaymentEvent();
            payment.setPaymentId(paymentEvent.getPaymentId());
            payment.setAmount(paymentEvent.getAmount());
            payment.setStatus(paymentEvent.getStatus());
            payment.setOrderId(paymentEvent.getOrderId());
           notificationService.saveEvent(payment);

        }catch (Exception e){
            e.printStackTrace();
        }

    }

    @KafkaListener(topics = "test-events" ,groupId = "notification-group")
    public void listenPaymentUpdates2(String message){
        try{
            log.info("Received Message : {}",message);
            PaymentEventVO paymentEvent = objectMapper.readValue(message, PaymentEventVO.class);

            log.info("Received Payment Notification. payment Id:{} amount {}",paymentEvent.getPaymentId(),paymentEvent.getAmount());

        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
