package org.example;

/**
 * Demo Materi Modul 1 - Unit Testing (NumberUtils dengan perbaikan isOdd).
 */
public class NumberUtils {

    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static boolean isOdd(int n) {
        return n % 2 != 0;
    }

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isDecimal(double n) {
        return n % 1 != 0;
    }
}
