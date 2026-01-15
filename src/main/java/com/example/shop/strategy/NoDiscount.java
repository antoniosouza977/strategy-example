package com.example.shop.strategy;

import com.example.shop.Order;

public class NoDiscount implements DiscountMethod {

    @Override
    public double calculate(Order order) {
        return 0.0;
    }
}
