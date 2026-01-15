package com.example.calculator.nopattern;

public class Calculator {

    public double calculate(String operation, double a, double b) {
        if ("add".equalsIgnoreCase(operation)) {
            return a + b;
        } else if ("subtract".equalsIgnoreCase(operation)) {
            return a - b;
        } else if ("multiply".equalsIgnoreCase(operation)) {
            return a * b;
        } else if ("divide".equalsIgnoreCase(operation)) {
            if (b == 0) {
                throw new IllegalArgumentException("Cannot divide by zero");
            }
            return a / b;
        } else {
            throw new IllegalArgumentException("Unknown operation: " + operation);
        }
    }
}
