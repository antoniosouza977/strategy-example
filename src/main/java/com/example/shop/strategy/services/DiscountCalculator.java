package com.example.shop.strategy.services;

import com.example.shop.Order;
import com.example.shop.strategy.CouponDiscount;
import com.example.shop.strategy.DiscountMethod;

public class DiscountCalculator {
    public double calculateDiscount(Order order) {
        DiscountMethod paymentMethod = GetDiscountPaymentMethodStrategy.getMethod(order);
        DiscountMethod couponMethod = new CouponDiscount();

        return Double.max(paymentMethod.calculate(order), couponMethod.calculate(order));
    }
}
