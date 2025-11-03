package com.sanjaycodes.api_gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping
@RestController
public class FallbackController {

    @RequestMapping(value = "/userServiceFallback", method = {RequestMethod.GET, RequestMethod.POST})
    public  String userServiceFallback(){
         return "User service is taking longer than Expected. please try again later";
    }

    @RequestMapping(value = "/productServiceFallback", method = {RequestMethod.GET, RequestMethod.POST})
    public  String productServiceFallback(){
        return "product  service is taking longer than Expected. please try again later";
    }


    @RequestMapping(value = "/paymentServiceFallback", method = {RequestMethod.GET, RequestMethod.POST})
    public  String paymentServiceFallback(){
        return "Payment service is taking longer than Expected. please try again later";
    }
}
