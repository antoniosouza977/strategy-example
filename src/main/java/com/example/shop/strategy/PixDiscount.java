package com.example.shop.strategy;

import com.example.shop.Order;

public class PixDiscount implements DiscountMethod {

    @Override
    public double calculate(Order order) {
        return order.totalPrice() * 0.07;
    }
}
