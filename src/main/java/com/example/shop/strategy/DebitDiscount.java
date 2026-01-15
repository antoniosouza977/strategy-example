package com.example.shop.strategy;

import com.example.shop.Order;

public class DebitDiscount implements DiscountMethod {

    @Override
    public double calculate(Order order) {
        if (order.totalPrice() > 100.00) {
            return order.totalPrice() * 0.05;
        }

        return order.totalPrice() * 0.02;
    }
}
