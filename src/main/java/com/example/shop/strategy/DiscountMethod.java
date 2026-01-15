package com.example.shop.strategy;

import com.example.shop.Order;

public interface DiscountMethod {
    double calculate(Order order);
}
