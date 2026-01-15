package com.example.shop.nopattern;

import com.example.shop.Order;
import com.example.shop.PaymentMethod;

public class DiscountCalculator {

    public double calculateDiscount(Order order) {
        double paymentMethodDiscount = 0.0;
        double couponDiscountValue = 0.0;

        if (order.getPaymentMethod() == PaymentMethod.PIX) {
            paymentMethodDiscount = order.totalPrice() * 0.07;
        } else if (order.getPaymentMethod() == PaymentMethod.DEBIT_CARD) {
            if (order.totalPrice() > 100) {
                paymentMethodDiscount = order.totalPrice() * 0.05;
            } else {
                paymentMethodDiscount = order.totalPrice() * 0.02;
            }
        }
        if (order.hasCoupon()) {
            couponDiscountValue = order.getCoupon().discount();
        }

        return Double.max(paymentMethodDiscount, couponDiscountValue);
    }
}
