package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // Verifies addition handles negative numbers and produces a negative result when needed.
    @Test
    void addHandlesNegativeNumbers() {
        assertEquals(-7.0, calculator.add(-2.5, -4.5), DELTA);
        assertEquals(1.5, calculator.add(4.0, -2.5), DELTA);
    }

    // Verifies subtraction works for positive, negative, and non-integer results within DELTA.
    @Test
    void subtractReturnsDifferenceOfTwoNumbers() {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), DELTA);
        assertEquals(-8.0, calculator.subtract(-5.0, 3.0), DELTA);
        assertEquals(0.2, calculator.subtract(0.3, 0.1), DELTA);
    }

    // Verifies multiplication works across positive, negative, and zero operands.
    @Test
    void multiplyReturnsProductOfTwoNumbers() {
        assertEquals(12.0, calculator.multiply(3.0, 4.0), DELTA);
        assertEquals(-12.0, calculator.multiply(-3.0, 4.0), DELTA);
        assertEquals(0.0, calculator.multiply(0.0, 9.5), DELTA);
    }

    // Verifies standard division with non-integer quotients and negative operands.
    @Test
    void divideReturnsQuotientForValidDivisor() {
        assertEquals(3.5, calculator.divide(7.0, 2.0), DELTA);
        assertEquals(-2.5, calculator.divide(-5.0, 2.0), DELTA);
    }

    // Verifies division by zero throws IllegalArgumentException because division by zero is undefined.
    @Test
    void divideByZeroThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(7.0, 0.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0.0, 0.0));
    }

    // Verifies integer exponentiation for positive, zero, and negative exponents.
    @Test
    void powerComputesIntegerExponents() {
        assertEquals(8.0, calculator.power(2.0, 3), DELTA);
        assertEquals(1.0, calculator.power(5.0, 0), DELTA);
        assertEquals(0.25, calculator.power(2.0, -2), DELTA);
    }

    // Verifies raising zero to a negative exponent throws IllegalArgumentException as undefined.
    @Test
    void powerWithZeroBaseAndNegativeExponentThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0.0, -1));
    }

    // Verifies square root for positive inputs, zero boundary, and fractional results.
    @Test
    void sqrtReturnsSquareRootForNonNegativeNumbers() {
        assertEquals(4.0, calculator.sqrt(16.0), DELTA);
        assertEquals(0.0, calculator.sqrt(0.0), DELTA);
        assertEquals(Math.sqrt(2.0), calculator.sqrt(2.0), DELTA);
    }

    // Verifies square root of a negative number throws IllegalArgumentException since it is not a real number.
    @Test
    void sqrtOfNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-4.0));
    }

    // Verifies factorial base cases (0! = 1, 1! = 1), standard values, and largest valid long (20!).
    @Test
    void factorialComputesValidNonNegativeIntegers() {
        assertEquals(1L, calculator.factorial(0));
        assertEquals(1L, calculator.factorial(1));
        assertEquals(120L, calculator.factorial(5));
        assertEquals(2432902008176640000L, calculator.factorial(20));
    }

    // Verifies negative inputs throw IllegalArgumentException because factorial is undefined for negative integers.
    @Test
    void factorialOfNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }

    // Verifies factorial overflow throws ArithmeticException when result exceeds Long.MAX_VALUE (starting at 21!).
    @Test
    void factorialOverflowThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
    }
}
