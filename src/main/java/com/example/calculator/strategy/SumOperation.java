package com.example.calculator.strategy;

public class SumOperation implements Operation{
    @Override
    public double apply(double a, double b) {
        return a + b;
    }
}
