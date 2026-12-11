package uk.gov.ch.training;

public final class Fraction {
    private final int num;
    private final int den;


    public Fraction(int num, int den) {

        if (den == 0) {
            throw new IllegalArgumentException("Denominator can't be zero");
        }

        if (den < 0) {
            num = -num;
            den = -den;
        }

        this.num = num;
        this.den = den;
    }

    public double toDouble() {
        return (double) num / den;
    }

    public Fraction add(Fraction other) {
        int newNum = num * other.den + other.num * den;
        int newDen = den * other.den;
        return new Fraction(newNum, newDen);
    }

    public Fraction subtract(Fraction other) {
        int newNum = num * other.den - other.num * den;
        int newDen = den * other.den;
        return new Fraction(newNum, newDen);
    }

    public Fraction multiply(Fraction other) {
        int newNum = num * other.num;
        int newDen = den * other.den;
        return new Fraction(newNum, newDen);
    }

    public Fraction divide(Fraction other) {
        if (other.num == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        int newNum = num * other.den;
        int newDen = den * other.num;
        return new Fraction(newNum, newDen);
    }


    }

