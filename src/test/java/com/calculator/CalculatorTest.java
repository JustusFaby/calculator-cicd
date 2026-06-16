package com.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * CalculatorTest - Comprehensive JUnit 5 test suite for the Calculator class.
 * <p>
 * This test class demonstrates modern JUnit 5 features including:
 * <ul>
 *   <li>{@link Nested} - Organizes tests by operation for clarity</li>
 *   <li>{@link DisplayName} - Provides human-readable test descriptions</li>
 *   <li>{@link ParameterizedTest} - Runs the same test logic with multiple inputs</li>
 *   <li>{@link CsvSource} - Supplies inline CSV data for parameterized tests</li>
 *   <li>{@link BeforeEach} - Sets up a fresh Calculator instance before each test</li>
 * </ul>
 * </p>
 *
 * <h2>Test Coverage:</h2>
 * <ul>
 *   <li>Positive numbers, negative numbers, zero</li>
 *   <li>Floating-point precision edge cases</li>
 *   <li>Large values and overflow scenarios</li>
 *   <li>Exception handling (division by zero)</li>
 *   <li>Identity and commutative properties</li>
 * </ul>
 *
 * @author CI/CD Demo Project
 * @version 1.0.0
 */
@DisplayName("Calculator Test Suite")
class CalculatorTest {

    // The Calculator instance under test, re-created before each test method
    private Calculator calculator;

    /**
     * Sets up a fresh Calculator instance before each test.
     * This ensures test isolation — no shared mutable state between tests.
     */
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // =========================================================================
    // Addition Tests
    // =========================================================================

    /**
     * Nested test class for the {@link Calculator#add(double, double)} method.
     * Groups all addition-related tests for better organization and readability.
     */
    @Nested
    @DisplayName("Addition Tests")
    class AdditionTests {

        @Test
        @DisplayName("Should add two positive numbers correctly")
        void testAddTwoPositiveNumbers() {
            // Arrange & Act
            double result = calculator.add(3.0, 7.0);

            // Assert
            assertEquals(10.0, result, "3.0 + 7.0 should equal 10.0");
        }

        @Test
        @DisplayName("Should add two negative numbers correctly")
        void testAddTwoNegativeNumbers() {
            double result = calculator.add(-4.0, -6.0);
            assertEquals(-10.0, result, "(-4.0) + (-6.0) should equal -10.0");
        }

        @Test
        @DisplayName("Should add a positive and a negative number")
        void testAddPositiveAndNegative() {
            double result = calculator.add(10.0, -3.0);
            assertEquals(7.0, result, "10.0 + (-3.0) should equal 7.0");
        }

        @Test
        @DisplayName("Should return the same number when adding zero (identity property)")
        void testAddWithZero() {
            // Zero is the identity element for addition
            assertEquals(5.0, calculator.add(5.0, 0.0), "5.0 + 0.0 should equal 5.0");
            assertEquals(5.0, calculator.add(0.0, 5.0), "0.0 + 5.0 should equal 5.0");
        }

        @Test
        @DisplayName("Should return zero when adding zero to zero")
        void testAddZeroToZero() {
            assertEquals(0.0, calculator.add(0.0, 0.0), "0.0 + 0.0 should equal 0.0");
        }

        @Test
        @DisplayName("Should handle floating-point decimals")
        void testAddDecimals() {
            double result = calculator.add(0.1, 0.2);
            // Use delta for floating-point comparison to account for IEEE 754 precision
            assertEquals(0.3, result, 1e-10, "0.1 + 0.2 should be approximately 0.3");
        }

        @Test
        @DisplayName("Should handle large numbers")
        void testAddLargeNumbers() {
            double result = calculator.add(1_000_000.0, 2_000_000.0);
            assertEquals(3_000_000.0, result, "1M + 2M should equal 3M");
        }

        /**
         * Parameterized test that verifies addition with multiple input combinations.
         * Each CSV row represents: operand1, operand2, expected result.
         */
        @ParameterizedTest(name = "{0} + {1} = {2}")
        @DisplayName("Should compute correct sums for various inputs")
        @CsvSource({
                "1.0,    1.0,    2.0",
                "2.5,    3.5,    6.0",
                "-1.0,   1.0,    0.0",
                "100.0,  200.0,  300.0",
                "-50.0,  -25.0,  -75.0"
        })
        void testAddParameterized(double a, double b, double expected) {
            assertEquals(expected, calculator.add(a, b), 1e-10,
                    () -> String.format("%.2f + %.2f should equal %.2f", a, b, expected));
        }
    }

    // =========================================================================
    // Subtraction Tests
    // =========================================================================

    /**
     * Nested test class for the {@link Calculator#subtract(double, double)} method.
     */
    @Nested
    @DisplayName("Subtraction Tests")
    class SubtractionTests {

        @Test
        @DisplayName("Should subtract two positive numbers correctly")
        void testSubtractTwoPositiveNumbers() {
            double result = calculator.subtract(10.0, 4.0);
            assertEquals(6.0, result, "10.0 - 4.0 should equal 6.0");
        }

        @Test
        @DisplayName("Should produce a negative result when subtracting a larger number")
        void testSubtractLargerFromSmaller() {
            double result = calculator.subtract(3.0, 8.0);
            assertEquals(-5.0, result, "3.0 - 8.0 should equal -5.0");
        }

        @Test
        @DisplayName("Should subtract negative numbers correctly (double negation)")
        void testSubtractNegativeNumbers() {
            // Subtracting a negative is equivalent to addition
            double result = calculator.subtract(5.0, -3.0);
            assertEquals(8.0, result, "5.0 - (-3.0) should equal 8.0");
        }

        @Test
        @DisplayName("Should return zero when subtracting a number from itself")
        void testSubtractSameNumber() {
            double result = calculator.subtract(42.0, 42.0);
            assertEquals(0.0, result, "42.0 - 42.0 should equal 0.0");
        }

        @Test
        @DisplayName("Should return the same number when subtracting zero")
        void testSubtractZero() {
            assertEquals(7.0, calculator.subtract(7.0, 0.0), "7.0 - 0.0 should equal 7.0");
        }

        @Test
        @DisplayName("Should handle floating-point decimals in subtraction")
        void testSubtractDecimals() {
            double result = calculator.subtract(5.5, 2.3);
            assertEquals(3.2, result, 1e-10, "5.5 - 2.3 should be approximately 3.2");
        }

        /**
         * Parameterized test for subtraction with various input combinations.
         */
        @ParameterizedTest(name = "{0} - {1} = {2}")
        @DisplayName("Should compute correct differences for various inputs")
        @CsvSource({
                "10.0,   5.0,    5.0",
                "0.0,    5.0,    -5.0",
                "-10.0,  -5.0,   -5.0",
                "100.0,  100.0,  0.0",
                "3.14,   1.14,   2.0"
        })
        void testSubtractParameterized(double a, double b, double expected) {
            assertEquals(expected, calculator.subtract(a, b), 1e-10,
                    () -> String.format("%.2f - %.2f should equal %.2f", a, b, expected));
        }
    }

    // =========================================================================
    // Multiplication Tests
    // =========================================================================

    /**
     * Nested test class for the {@link Calculator#multiply(double, double)} method.
     */
    @Nested
    @DisplayName("Multiplication Tests")
    class MultiplicationTests {

        @Test
        @DisplayName("Should multiply two positive numbers correctly")
        void testMultiplyTwoPositiveNumbers() {
            double result = calculator.multiply(4.0, 5.0);
            assertEquals(20.0, result, "4.0 × 5.0 should equal 20.0");
        }

        @Test
        @DisplayName("Should return negative when multiplying positive by negative")
        void testMultiplyPositiveByNegative() {
            double result = calculator.multiply(3.0, -4.0);
            assertEquals(-12.0, result, "3.0 × (-4.0) should equal -12.0");
        }

        @Test
        @DisplayName("Should return positive when multiplying two negative numbers")
        void testMultiplyTwoNegativeNumbers() {
            // Negative × Negative = Positive
            double result = calculator.multiply(-3.0, -4.0);
            assertEquals(12.0, result, "(-3.0) × (-4.0) should equal 12.0");
        }

        @Test
        @DisplayName("Should return zero when multiplying by zero")
        void testMultiplyByZero() {
            // Zero property: anything × 0 = 0
            assertEquals(0.0, calculator.multiply(5.0, 0.0), "5.0 × 0.0 should equal 0.0");
            assertEquals(0.0, calculator.multiply(0.0, 5.0), "0.0 × 5.0 should equal 0.0");
            assertEquals(0.0, calculator.multiply(0.0, 0.0), "0.0 × 0.0 should equal 0.0");
        }

        @Test
        @DisplayName("Should return the same number when multiplying by one (identity property)")
        void testMultiplyByOne() {
            // One is the identity element for multiplication
            assertEquals(7.0, calculator.multiply(7.0, 1.0), "7.0 × 1.0 should equal 7.0");
            assertEquals(7.0, calculator.multiply(1.0, 7.0), "1.0 × 7.0 should equal 7.0");
        }

        @Test
        @DisplayName("Should handle floating-point multiplication")
        void testMultiplyDecimals() {
            double result = calculator.multiply(2.5, 4.0);
            assertEquals(10.0, result, "2.5 × 4.0 should equal 10.0");
        }

        @Test
        @DisplayName("Should handle large numbers without overflow in double range")
        void testMultiplyLargeNumbers() {
            double result = calculator.multiply(1e10, 1e10);
            assertEquals(1e20, result, "1e10 × 1e10 should equal 1e20");
        }

        /**
         * Parameterized test for multiplication with various input combinations.
         */
        @ParameterizedTest(name = "{0} × {1} = {2}")
        @DisplayName("Should compute correct products for various inputs")
        @CsvSource({
                "2.0,   3.0,    6.0",
                "-2.0,  3.0,    -6.0",
                "-2.0,  -3.0,   6.0",
                "0.5,   0.5,    0.25",
                "10.0,  0.1,    1.0"
        })
        void testMultiplyParameterized(double a, double b, double expected) {
            assertEquals(expected, calculator.multiply(a, b), 1e-10,
                    () -> String.format("%.2f × %.2f should equal %.2f", a, b, expected));
        }
    }

    // =========================================================================
    // Division Tests
    // =========================================================================

    /**
     * Nested test class for the {@link Calculator#divide(double, double)} method.
     * Includes thorough edge case and exception handling tests.
     */
    @Nested
    @DisplayName("Division Tests")
    class DivisionTests {

        @Test
        @DisplayName("Should divide two positive numbers correctly")
        void testDivideTwoPositiveNumbers() {
            double result = calculator.divide(10.0, 2.0);
            assertEquals(5.0, result, "10.0 ÷ 2.0 should equal 5.0");
        }

        @Test
        @DisplayName("Should return negative when dividing positive by negative")
        void testDividePositiveByNegative() {
            double result = calculator.divide(10.0, -2.0);
            assertEquals(-5.0, result, "10.0 ÷ (-2.0) should equal -5.0");
        }

        @Test
        @DisplayName("Should return positive when dividing two negative numbers")
        void testDivideTwoNegativeNumbers() {
            double result = calculator.divide(-10.0, -2.0);
            assertEquals(5.0, result, "(-10.0) ÷ (-2.0) should equal 5.0");
        }

        @Test
        @DisplayName("Should return zero when dividing zero by a non-zero number")
        void testDivideZeroByNonZero() {
            assertEquals(0.0, calculator.divide(0.0, 5.0), "0.0 ÷ 5.0 should equal 0.0");
        }

        @Test
        @DisplayName("Should return the same number when dividing by one")
        void testDivideByOne() {
            assertEquals(9.0, calculator.divide(9.0, 1.0), "9.0 ÷ 1.0 should equal 9.0");
        }

        @Test
        @DisplayName("Should return one when dividing a number by itself")
        void testDivideNumberByItself() {
            assertEquals(1.0, calculator.divide(42.0, 42.0), "42.0 ÷ 42.0 should equal 1.0");
        }

        @Test
        @DisplayName("Should handle fractional results correctly")
        void testDivideWithFractionalResult() {
            double result = calculator.divide(1.0, 3.0);
            assertEquals(0.3333333333, result, 1e-10,
                    "1.0 ÷ 3.0 should be approximately 0.3333...");
        }

        @Test
        @DisplayName("Should handle small decimal division")
        void testDivideSmallDecimals() {
            double result = calculator.divide(0.1, 0.2);
            assertEquals(0.5, result, 1e-10, "0.1 ÷ 0.2 should equal 0.5");
        }

        // --- Exception Handling Tests ---

        @Test
        @DisplayName("Should throw ArithmeticException when dividing by zero")
        void testDivideByZero() {
            // Verify that dividing by zero throws the expected exception
            ArithmeticException exception = assertThrows(
                    ArithmeticException.class,
                    () -> calculator.divide(10.0, 0.0),
                    "Division by zero should throw ArithmeticException"
            );

            // Verify the exception message is informative
            assertEquals("Division by zero is not allowed", exception.getMessage(),
                    "Exception message should clearly state the error");
        }

        @Test
        @DisplayName("Should throw ArithmeticException when dividing zero by zero")
        void testDivideZeroByZero() {
            // Edge case: 0/0 is mathematically indeterminate — should still throw
            assertThrows(
                    ArithmeticException.class,
                    () -> calculator.divide(0.0, 0.0),
                    "0.0 ÷ 0.0 should throw ArithmeticException"
            );
        }

        @Test
        @DisplayName("Should throw ArithmeticException when dividing negative number by zero")
        void testDivideNegativeByZero() {
            assertThrows(
                    ArithmeticException.class,
                    () -> calculator.divide(-5.0, 0.0),
                    "(-5.0) ÷ 0.0 should throw ArithmeticException"
            );
        }

        /**
         * Parameterized test for division with various valid input combinations.
         */
        @ParameterizedTest(name = "{0} ÷ {1} = {2}")
        @DisplayName("Should compute correct quotients for various inputs")
        @CsvSource({
                "100.0,  10.0,   10.0",
                "9.0,    3.0,    3.0",
                "-12.0,  4.0,    -3.0",
                "7.0,    2.0,    3.5",
                "1.0,    8.0,    0.125"
        })
        void testDivideParameterized(double a, double b, double expected) {
            assertEquals(expected, calculator.divide(a, b), 1e-10,
                    () -> String.format("%.2f ÷ %.2f should equal %.4f", a, b, expected));
        }
    }

    // =========================================================================
    // Cross-Operation & Integration Tests
    // =========================================================================

    /**
     * Tests that verify behavior across multiple operations,
     * ensuring the Calculator works correctly as a cohesive unit.
     */
    @Nested
    @DisplayName("Cross-Operation Tests")
    class CrossOperationTests {

        @Test
        @DisplayName("Should verify mathematical identity: (a + b) - b = a")
        void testAddThenSubtract() {
            double a = 15.0;
            double b = 7.0;
            double result = calculator.subtract(calculator.add(a, b), b);
            assertEquals(a, result, 1e-10, "(a + b) - b should equal a");
        }

        @Test
        @DisplayName("Should verify mathematical identity: (a * b) / b = a")
        void testMultiplyThenDivide() {
            double a = 12.0;
            double b = 4.0;
            double result = calculator.divide(calculator.multiply(a, b), b);
            assertEquals(a, result, 1e-10, "(a × b) ÷ b should equal a");
        }

        @Test
        @DisplayName("Should correctly chain multiple operations")
        void testChainedOperations() {
            // Compute: ((10 + 5) * 2) - 10 = 20
            double step1 = calculator.add(10.0, 5.0);        // 15.0
            double step2 = calculator.multiply(step1, 2.0);   // 30.0
            double result = calculator.subtract(step2, 10.0);  // 20.0
            assertEquals(20.0, result, "((10 + 5) × 2) - 10 should equal 20");
        }

        @Test
        @DisplayName("Should verify commutative property of addition: a + b = b + a")
        void testAdditionCommutative() {
            double a = 13.0;
            double b = 29.0;
            assertEquals(calculator.add(a, b), calculator.add(b, a),
                    "Addition should be commutative");
        }

        @Test
        @DisplayName("Should verify commutative property of multiplication: a * b = b * a")
        void testMultiplicationCommutative() {
            double a = 6.0;
            double b = 9.0;
            assertEquals(calculator.multiply(a, b), calculator.multiply(b, a),
                    "Multiplication should be commutative");
        }

        @Test
        @DisplayName("Should verify distributive property: a * (b + c) = a*b + a*c")
        void testDistributiveProperty() {
            double a = 3.0;
            double b = 4.0;
            double c = 5.0;

            double leftSide = calculator.multiply(a, calculator.add(b, c));
            double rightSide = calculator.add(
                    calculator.multiply(a, b),
                    calculator.multiply(a, c)
            );

            assertEquals(leftSide, rightSide, 1e-10,
                    "a × (b + c) should equal (a × b) + (a × c)");
        }
    }

    // =========================================================================
    // Power Tests
    // =========================================================================

    /**
     * Nested test class for the {@link Calculator#power(double, double)} method.
     * Tests exponentiation with positive, negative, zero, and fractional exponents.
     */
    @Nested
    @DisplayName("Power Tests")
    class PowerTests {

        @Test
        @DisplayName("Should compute positive integer exponents correctly")
        void testPowerPositiveExponent() {
            assertEquals(8.0, calculator.power(2.0, 3.0), "2^3 should equal 8");
        }

        @Test
        @DisplayName("Should return 1 when exponent is zero")
        void testPowerZeroExponent() {
            // Any non-zero number raised to 0 equals 1
            assertEquals(1.0, calculator.power(5.0, 0.0), "5^0 should equal 1");
            assertEquals(1.0, calculator.power(-3.0, 0.0), "(-3)^0 should equal 1");
        }

        @Test
        @DisplayName("Should return the base when exponent is one")
        void testPowerExponentOne() {
            assertEquals(7.0, calculator.power(7.0, 1.0), "7^1 should equal 7");
        }

        @Test
        @DisplayName("Should handle negative exponents (reciprocal)")
        void testPowerNegativeExponent() {
            double result = calculator.power(2.0, -1.0);
            assertEquals(0.5, result, 1e-10, "2^(-1) should equal 0.5");
        }

        @Test
        @DisplayName("Should compute square root via fractional exponent")
        void testPowerFractionalExponent() {
            double result = calculator.power(9.0, 0.5);
            assertEquals(3.0, result, 1e-10, "9^0.5 should equal 3.0 (square root)");
        }

        @Test
        @DisplayName("Should return zero when base is zero and exponent is positive")
        void testPowerZeroBase() {
            assertEquals(0.0, calculator.power(0.0, 5.0), "0^5 should equal 0");
        }

        @Test
        @DisplayName("Should handle large exponents")
        void testPowerLargeExponent() {
            assertEquals(1024.0, calculator.power(2.0, 10.0), "2^10 should equal 1024");
        }

        /**
         * Parameterized test for power with various input combinations.
         */
        @ParameterizedTest(name = "{0} ^ {1} = {2}")
        @DisplayName("Should compute correct powers for various inputs")
        @CsvSource({
                "2.0,   4.0,    16.0",
                "3.0,   3.0,    27.0",
                "10.0,  2.0,    100.0",
                "5.0,   0.0,    1.0",
                "4.0,   0.5,    2.0"
        })
        void testPowerParameterized(double base, double exponent, double expected) {
            assertEquals(expected, calculator.power(base, exponent), 1e-10,
                    () -> String.format("%.2f ^ %.2f should equal %.2f", base, exponent, expected));
        }
    }
}
