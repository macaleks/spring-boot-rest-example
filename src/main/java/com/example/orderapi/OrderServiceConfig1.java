package com.example.orderapi;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@ConditionalOnMissingBean(OrderServiceConfig2.class)
@Configuration
public class OrderServiceConfig1 {

    @Bean
    public OrderService orderService() {
        return new OrderServiceImpl1();
    }
}
