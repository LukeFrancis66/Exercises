package uk.gov.ch.training;

public class Calculator {
    public int add(int i, int i1) {
        return i + i1;
    }

    public int subtract(int i, int i1) {
        return i - i1;
    }

    public int multiply(int i, int i1) {
        return i * i1;
    }

    /**
     * Integer division, truncating towards zero.
     *
     * @throws ArithmeticException if {@code i1} is zero. This is the contract: callers must not pass zero,
     *                             and failing loudly is better than returning a made-up value such as 0.
     */
    public int divide(int i, int i1) {
        return i / i1;
    }
}
