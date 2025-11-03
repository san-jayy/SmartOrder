package com.sanjaycodes.order_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }

    /**
     * ✅ CORRECT FIX: Inject the RestTemplateBuilder and use it to build the RestTemplate.
     * The builder automatically includes the tracing interceptor.
     */
    @Bean
    @LoadBalanced
    RestTemplate restTemplate(RestTemplateBuilder builder) {
        // The builder is already pre-configured with tracing interceptors by Micrometer
        // and its build() method returns a RestTemplate wrapped with them.
        return builder.build();
    }
}
