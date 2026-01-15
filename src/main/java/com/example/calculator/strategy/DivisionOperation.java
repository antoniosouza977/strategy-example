package com.example.calculator.strategy;

public class DivisionOperation implements Operation{
    @Override
    public double apply(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisão por zero");
        }
        return a / b;
    }
}
