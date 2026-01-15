package com.example.calculator.strategy;

import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        HashMap<Integer, Operation> operations = new HashMap<>();
        operations.put(1, new SumOperation());
        operations.put(2, new SubOperation());
        operations.put(3, new MultiplyOperation());
        operations.put(4, new DivisionOperation());

        System.out.print("Informe o primeiro valor: ");
        double a = scanner.nextDouble();

        System.out.print("Informe o segundo valor: ");
        double b = scanner.nextDouble();

        System.out.println("Opções:");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.print("Qual operação deseja realizar? ");

        int operation = scanner.nextInt();

        System.out.println(
                Calculator.calculate(operations.get(operation), a, b)
        );

        scanner.close();
    }
}
