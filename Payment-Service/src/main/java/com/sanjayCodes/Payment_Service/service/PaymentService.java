package com.sanjayCodes.Payment_Service.service;

import com.sanjayCodes.Payment_Service.dto.PaymentEvent;
import com.sanjayCodes.Payment_Service.entity.Payment;
import com.sanjayCodes.Payment_Service.producer.PaymentEventProducer;
import com.sanjayCodes.Payment_Service.repository.PaymentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@Slf4j
public class PaymentService {

    @Autowired
    PaymentRepository paymentRepository;

    @Autowired
    PaymentEventProducer paymentEventProducer;

    public  Optional<Payment> getPaymentDetailsById(Long id) {
        return  paymentRepository.findById(id);
    }

    public Payment savePayment(Payment payment) {
        log.info("Received Payment Request for payment Id : {}",payment.getId());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setTransactionId(new Random().nextInt());
        payment.setStatus("SUCCESS");
        paymentRepository.save(payment);
        log.info("Payment Saved, Triggering Payment Notification via Kafka  : {}",payment.getId());
        PaymentEvent paymentEvent = new PaymentEvent(payment.getId(),payment.getOrderId(),payment.getStatus(),payment.getAmount());
        paymentEventProducer.sendPaymentEvent(paymentEvent);
        return payment;
    }

    public Optional<Payment> getPaymentDetailsByOrderId(Long id) {
        return  paymentRepository.findByOrderId(id);
    }
}
