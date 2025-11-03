package com.sanjayCodes.Payment_Service.producer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sanjayCodes.Payment_Service.dto.PaymentEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PaymentEventProducer {

    public static final String TOPIC = "payment-events";
    public static final String TOPIC2 = "test-events";
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    public void sendPaymentEvent(PaymentEvent paymentEvent) {
        try {
            String message = objectMapper.writeValueAsString(paymentEvent);
            kafkaTemplate.send(TOPIC, message);
            System.out.println("payment event sent to kafka");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


}
