package com.example.shop.strategy;

import com.example.shop.Coupon;
import com.example.shop.Order;
import com.example.shop.PaymentMethod;
import com.example.shop.Product;
import com.example.shop.strategy.services.DiscountCalculator;

public class Main {

    public static void main(String[] args) {
        Product p1 = new Product("P1", 100.0);
        Product p2 = new Product("P2", 20.0);

        Order order = new Order(PaymentMethod.CREDIT_CARD);
        order.addProduct(p1);
        order.addProduct(p2);
//        order.setCoupon(new Coupon("123", 5.0));

        DiscountCalculator discountCalculator = new DiscountCalculator();
        Double discount = discountCalculator.calculateDiscount(order);
        System.out.println("Total: " + order.totalPrice());
        System.out.println("Desconto: " + discount);
        System.out.println("Valor a pagar:" + (order.totalPrice() - discount));
    }

}
