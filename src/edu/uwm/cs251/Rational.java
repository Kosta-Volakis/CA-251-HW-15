package edu.uwm.cs251;

import java.math.BigInteger;

public final class Rational implements Comparable<Rational> {

    private final int num;
    private final int den;

    public Rational(int n) {
        num = n;
        den = 1;
    }

    public static long gcd(long a, long b) {
        return BigInteger.valueOf(a).abs()
                .gcd(BigInteger.valueOf(b).abs()).longValue();
    }

    public Rational(int m, int n) {
        this((long)m, (long)n);
    }

    private Rational(long m, long n) {
        if (n == 0) {
            throw new ArithmeticException("Denominator cannot be zero");
        }

        BigInteger numerator = BigInteger.valueOf(m);
        BigInteger denominator = BigInteger.valueOf(n);
        BigInteger divisor = numerator.abs().gcd(denominator.abs());
        numerator = numerator.divide(divisor);
        denominator = denominator.divide(divisor);

        if (denominator.signum() < 0) {
            numerator = numerator.negate();
            denominator = denominator.negate();
        }

        num = numerator.intValueExact();
        den = denominator.intValueExact();
    }

    public static final Rational ZERO = new Rational(0);
    public static final Rational ONE = new Rational(1);
    public static final Rational TWO = new Rational(2);
    public static final Rational HALF = new Rational(1, 2);


    public String toString() {
        return num + "/" + den;
    }

    public static Rational fromString(String s) {
        int slash = s.indexOf('/');

        if (slash < 0) {
            throw new IllegalArgumentException("Missing slash");
        }

        int m = Integer.parseInt(s.substring(0, slash));
        int n = Integer.parseInt(s.substring(slash + 1));

        return new Rational(m, n);
    }

    public double asDouble() {
        return (double)num / den;
    }

    public boolean equals(Object x) {
        if (this == x) return true;
        if (!(x instanceof Rational)) return false;
        Rational r = (Rational)x;
        return num == r.num && den == r.den;
    }

    public int hashCode() {
        return Double.hashCode(asDouble());
    }

    public int compareTo(Rational r) {
        return Long.compare((long)num * r.den, (long)r.num * den);
    }

    public Rational add(Rational r) {
        long numerator = (long)num * r.den + (long)r.num * den;
        long denominator = (long)den * r.den;
        return new Rational(numerator, denominator);
    }

    public Rational neg() {
        return new Rational(-(long)num, den);
    }

    public Rational mul(Rational r) {
        return new Rational((long)num * r.num, (long)den * r.den);
    }

    public Rational inv() {
        return new Rational(den, num);
    }
}
