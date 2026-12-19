package org.example;

/**
 * Demo Materi Modul 1 - Perbaikan Syntax Error & Logic Error.
 */
public class ErrorDemo {

    public static void main(String[] args) {
        // Perbaikan Syntax Error (penambahan titik koma)
        System.out.println("Hello World!");

        // Perbaikan Logic Error: menjumlahkan bilangan genap (angka[i] % 2 == 0)
        int[] angka = {1, 2, 3, 4, 5, 6};
        int jumlahBilanganGenap = hitungBilanganGenap(angka);
        System.out.println("Jumlah dari bilangan yang bernilai genap: " + jumlahBilanganGenap);
    }

    public static int hitungBilanganGenap(int[] angka) {
        int jumlah = 0;
        for (int value : angka) {
            if (value % 2 == 0) {
                jumlah += value;
            }
        }
        return jumlah;
    }
}
