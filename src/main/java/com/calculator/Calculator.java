package com.calculator;

public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a / b;
    }

    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("=== Calculator CI/CD Demo ===");
        System.out.println();

        double a = 20.0;
        double b = 5.0;

        System.out.printf("Addition:       %.2f + %.2f = %.2f%n", a, b, calculator.add(a, b));
        System.out.printf("Subtraction:    %.2f - %.2f = %.2f%n", a, b, calculator.subtract(a, b));
        System.out.printf("Multiplication: %.2f × %.2f = %.2f%n", a, b, calculator.multiply(a, b));
        System.out.printf("Division:       %.2f ÷ %.2f = %.2f%n", a, b, calculator.divide(a, b));
        System.out.printf("Power:          %.2f ^ %.2f = %.2f%n", 2.0, 10.0, calculator.power(2.0, 10.0));

        System.out.println();
        System.out.println("All operations completed successfully!");
    }
}
