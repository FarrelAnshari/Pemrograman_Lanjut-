package org.example;

import java.util.Scanner;

/**
 * Demo Materi Modul 1 - Defensive Programming & Code Review (SimpleCalculator).
 */
public class DefensiveCalculatorDemo {

    public static int division(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Pembagi tidak boleh nol");
        }
        return a / b;
    }

    public static int subtraction(int a, int b) {
        return a - b;
    }

    public static void stopIfNot(boolean condition, String errorMessage) {
        if (!condition) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 5;
        System.out.println("Hasil Pembagian: " + division(num1, num2));
        System.out.println("Hasil Pengurangan: " + subtraction(num1, num2));

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Masukkan jumlah angka yang akan dihitung rata-ratanya: ");
            int count = scanner.nextInt();
            stopIfNot(count > 0, "Jumlah angka harus lebih besar dari 0!");

            int[] numbers = new int[count];
            for (int i = 0; i < count; i++) {
                System.out.print("Angka ke-" + (i + 1) + ": ");
                numbers[i] = scanner.nextInt();
            }

            int sum = 0;
            for (int number : numbers) {
                sum += number;
            }
            System.out.println("Rata-rata: " + ((double) sum / count));
        }
    }
}
