package com.example.calculator.nopattern;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        double additionResult = calculator.calculate("add", 10, 5);
        System.out.println("Addition: 10 + 5 = " + additionResult);

        double subtractionResult = calculator.calculate("subtract", 10, 5);
        System.out.println("Subtraction: 10 - 5 = " + subtractionResult);

        double multiplicationResult = calculator.calculate("multiply", 10, 5);
        System.out.println("Multiplication: 10 * 5 = " + multiplicationResult);

        double divisionResult = calculator.calculate("divide", 10, 5);
        System.out.println("Division: 10 / 5 = " + divisionResult);
    }
}
