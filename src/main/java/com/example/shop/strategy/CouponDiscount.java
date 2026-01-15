package com.example.shop.strategy;

import com.example.shop.Order;

public class CouponDiscount implements DiscountMethod {

    @Override
    public double calculate(Order order) {
        return order.hasCoupon() ? order.getCoupon().discount() : 0.0;
    }
}
