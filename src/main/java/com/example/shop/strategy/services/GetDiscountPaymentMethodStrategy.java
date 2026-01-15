package com.example.shop.strategy.services;

import com.example.shop.Order;
import com.example.shop.strategy.DebitDiscount;
import com.example.shop.strategy.DiscountMethod;
import com.example.shop.strategy.NoDiscount;
import com.example.shop.strategy.PixDiscount;

public class GetDiscountPaymentMethodStrategy {

    public static DiscountMethod getMethod(Order order) {
        switch (order.getPaymentMethod()) {
            case PIX -> {
                return new PixDiscount();
            }
            case DEBIT_CARD -> {
                return new DebitDiscount();
            }
            default -> {
                return new NoDiscount();
            }
        }
    }
}
