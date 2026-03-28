package com.example.orderapi;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class OrderServiceConfig {

    @Bean("orderService1")
    @Primary
    public OrderService orderService1() {
        return new OrderServiceImpl1();
    }
}
