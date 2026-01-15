package com.example.shop;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final List<Product> products;
    private Double totalPrice;
    private Coupon coupon = null;
    private final PaymentMethod paymentMethod;

    public Order(PaymentMethod paymentMethod) {
        this.products = new ArrayList<>();
        this.totalPrice = 0.0;
        this.paymentMethod = paymentMethod;
    }

    public void addProduct(Product product) {
        products.add(product);
        totalPrice += product.price();
    }

    public List<Product> products() {
        return products;
    }

    public Double totalPrice() {
        return totalPrice;
    }

    public Coupon getCoupon() {
        return coupon;
    }

    public void setCoupon(Coupon coupon) {
        this.coupon = coupon;
    }

    public boolean hasCoupon() {
        return coupon != null;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }
}
