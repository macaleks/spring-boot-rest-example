package com.example.orderapi;

import org.springframework.stereotype.Service;

@Service("orderService2")
public class OrderServiceImpl2 implements OrderService {
    @Override
    public String getOrder() {
        return "Order2";
    }
}
