package org.example;

public class MinFinder {
    public static int findMin(int a, int b, int c) {
        if (a <= b && a <= c) {
            return a;
        } else if (b <= a && b <= c) {
            return b;
        } else {
            return c;
        }
    }

    public static void main(String[] args) {
        System.out.println("Skenario 1 -> Min(1, 2, 3) = " + findMin(1, 2, 3));
        System.out.println("Skenario 2 -> Min(-1, -2, -3) = " + findMin(-1, -2, -3));
        System.out.println("Skenario 3 -> Min(0, 0, 1) = " + findMin(0, 0, 1));
    }
}
