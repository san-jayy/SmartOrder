package com.sanjayCodes.Payment_Service.controller;

import com.sanjayCodes.Payment_Service.entity.Payment;
import com.sanjayCodes.Payment_Service.service.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/payment")
@Slf4j
public class PaymentController {
    @Autowired
    PaymentService paymentService;

    @PostMapping
    public ResponseEntity<?> savePayment(@RequestBody Payment payment) {

        Payment paymentResponse = paymentService.savePayment(payment);
        if (paymentResponse != null) {
            return new ResponseEntity<>(paymentResponse, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/{id}")
    public  ResponseEntity<?> getPaymentDetailsById(@PathVariable("id") Long id){
        Optional<Payment> paymentResponse = paymentService.getPaymentDetailsById(id);
        if(paymentResponse.isPresent()){
            Payment payment = paymentResponse.get();
            return  new ResponseEntity<>(payment,HttpStatus.OK);
        }
        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/order/{id}")
    public  ResponseEntity<?> getPaymentDetailsByOrderId(@PathVariable("id") Long id){
        Optional<Payment> paymentResponse = paymentService.getPaymentDetailsByOrderId(id);
        if(paymentResponse.isPresent()){
            Payment payment = paymentResponse.get();
            return  new ResponseEntity<>(payment,HttpStatus.OK);
        }
        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
