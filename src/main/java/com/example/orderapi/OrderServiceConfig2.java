package com.example.orderapi;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Profile("order2")
@Configuration
public class OrderServiceConfig2 extends OrderServiceConfig1 {

    public OrderService orderService() {
        return new OrderServiceImpl2();
    }
}
