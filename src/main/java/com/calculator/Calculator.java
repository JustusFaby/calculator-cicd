package com.calculator;

/**
 * Calculator - A production-ready arithmetic calculator.
 * <p>
 * This class provides fundamental arithmetic operations (add, subtract,
 * multiply, divide) with proper input validation and error handling.
 * It serves as the main application class for demonstrating CI/CD
 * pipelines with comprehensive test coverage.
 * </p>
 *
 * <h2>Supported Operations:</h2>
 * <ul>
 *   <li>{@link #add(double, double)} - Addition</li>
 *   <li>{@link #subtract(double, double)} - Subtraction</li>
 *   <li>{@link #multiply(double, double)} - Multiplication</li>
 *   <li>{@link #divide(double, double)} - Division (with zero-check)</li>
 * </ul>
 *
 * <h2>Design Decisions:</h2>
 * <ul>
 *   <li>Uses {@code double} for IEEE 754 floating-point arithmetic</li>
 *   <li>Throws {@link ArithmeticException} for division by zero rather
 *       than returning Infinity, to enforce explicit error handling</li>
 *   <li>All methods are instance methods to allow future extensibility
 *       (e.g., adding state for calculation history)</li>
 * </ul>
 *
 * @author CI/CD Demo Project
 * @version 1.0.0
 */
public class Calculator {

    /**
     * Adds two numbers together.
     *
     * @param a the first operand
     * @param b the second operand
     * @return the sum of {@code a} and {@code b}
     */
    public double add(double a, double b) {
        return a + b;
    }

    /**
     * Subtracts the second number from the first.
     *
     * @param a the minuend (number to subtract from)
     * @param b the subtrahend (number to subtract)
     * @return the difference {@code a - b}
     */
    public double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Multiplies two numbers together.
     *
     * @param a the first factor
     * @param b the second factor
     * @return the product of {@code a} and {@code b}
     */
    public double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Divides the first number by the second.
     * <p>
     * This method explicitly checks for division by zero and throws an
     * {@link ArithmeticException} rather than returning {@code Double.POSITIVE_INFINITY}
     * or {@code Double.NaN}. This design choice enforces proper error handling
     * by the caller.
     * </p>
     *
     * @param a the dividend (number to be divided)
     * @param b the divisor (number to divide by)
     * @return the quotient {@code a / b}
     * @throws ArithmeticException if {@code b} is zero
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a / b;
    }

    /**
     * Raises a base number to the power of an exponent.
     * <p>
     * Uses {@link Math#pow(double, double)} internally for accurate
     * computation of fractional and negative exponents.
     * </p>
     *
     * @param base     the base number
     * @param exponent the exponent to raise the base to
     * @return the result of {@code base} raised to {@code exponent}
     */
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    /**
     * Main entry point - demonstrates basic calculator operations.
     * <p>
     * This method showcases each arithmetic operation with sample values
     * and prints the results to standard output.
     * </p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("=== Calculator CI/CD Demo ===");
        System.out.println();

        // Demonstrate each operation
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
