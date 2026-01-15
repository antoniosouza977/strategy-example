package com.example.calculator.strategy;

public class Calculator {

    public static double calculate(Operation operation, double a, double b) {
        return operation.apply(a, b);
    }
}
