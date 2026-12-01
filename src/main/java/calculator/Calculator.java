package calculator;

/**
 * A simple calculator.
 * <p>
 * This JavaDoc is the specification: write your tests against it, not against your code.
 * <p>
 * <b>Error handling (applies to all methods):</b>
 * <ul>
 *     <li>If the result does not exist for the given arguments (the operation is mathematically undefined
 *         or the result is not a real number), the method throws {@link IllegalArgumentException}.</li>
 *     <li>If the result exists but does not fit in the return type of the method,
 *         the method throws {@link ArithmeticException}.</li>
 * </ul>
 * <p>
 * General rules:
 * <ul>
 *     <li>Do NOT change the package, the class name or the method signatures.
 *         The instructor's reference tests depend on them.</li>
 *     <li>All arguments are finite numbers (never NaN or Infinity). The {@code double} arguments are small
 *         enough that results of type {@code double} never overflow.</li>
 *     <li>Results of type {@code double} are compared with a tolerance (delta) of 1e-9.</li>
 *     <li>You may use {@link java.lang.Math}, as long as the results match the specification.</li>
 * </ul>
 */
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
        if (b == 0.0) {
            throw new IllegalArgumentException("Division by zero is undefined");
        }
        return a / b;
    }

    public double power(double base, int exponent) {
        if (base == 0.0 && exponent < 0) {
            throw new IllegalArgumentException("0 raised to a negative power is undefined");
        }
        return Math.pow(base, exponent);
    }

    public double sqrt(double x) {
        if (x < 0.0) {
            throw new IllegalArgumentException("Square root of a negative number is not a real number");
        }
        return Math.sqrt(x);
    }

    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative integers");
        }
        long result = 1L;
        for (int i = 2; i <= n; i++) {
            if (result > Long.MAX_VALUE / i) {
                throw new ArithmeticException("Factorial overflow for n = " + n);
            }
            result *= i;
        }
        return result;
    }
}
