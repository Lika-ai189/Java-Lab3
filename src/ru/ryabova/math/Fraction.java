package ru.ryabova.math;

public class Fraction implements Summable {
    private final int numerator;
    private final int denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
        }
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public Fraction(String text) {
        text = text.trim();
        int num;
        int den;
        if (text.contains("/")) {
            String[] parts = text.split("/");
            num = Integer.parseInt(parts[0].trim());
            den = Integer.parseInt(parts[1].trim());
        } else if (text.contains(".")) {
            boolean negative = text.startsWith("-");
            String unsigned = negative ? text.substring(1) : text;
            String[] parts = unsigned.split("\\.");
            int scale = (int) Math.pow(10, parts[1].length());
            int whole = Integer.parseInt(parts[0]);
            int frac = Integer.parseInt(parts[1]);
            num = whole * scale + frac;
            if (negative) {
                num = -num;
            }
            den = scale;
        } else {
            num = Integer.parseInt(text);
            den = 1;
        }
        if (den == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
        }
        if (den < 0) {
            num = -num;
            den = -den;
        }
        this.numerator = num;
        this.denominator = den;
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    @Override
    public double toDouble() {
        return (double) numerator / denominator;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}