import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Modul 1 - Tugas 1: Program menghitung rata-rata angka.
 * Perbaikan dari versi awal:
 * 1. Indeks perulangan penjumlahan diperbaiki dari i = 1 menjadi i = 0 agar elemen pertama ikut dihitung.
 * 2. Validasi jumlah angka (n > 0) untuk mencegah pembagian dengan nol / array berukuran negatif.
 * 3. Penanganan InputMismatchException saat pengguna memasukkan input non-angka.
 */
public class AverageCalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Masukkan jumlah angka: ");
            int n = scanner.nextInt();

            if (n <= 0) {
                throw new IllegalArgumentException("Jumlah angka harus lebih besar dari 0.");
            }

            int[] angka = new int[n];
            System.out.println("Masukkan " + n + " angka:");
            for (int i = 0; i < n; i++) {
                System.out.print("Angka ke-" + (i + 1) + ": ");
                angka[i] = scanner.nextInt();
            }

            double rataRata = hitungRataRata(angka);
            System.out.println("Rata-rata adalah: " + rataRata);
        } catch (InputMismatchException e) {
            System.out.println("Error: Input harus berupa bilangan bulat.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static double hitungRataRata(int[] angka) {
        if (angka == null || angka.length == 0) {
            throw new IllegalArgumentException("Array angka tidak boleh kosong.");
        }
        int total = 0;
        for (int i = 0; i < angka.length; i++) {
            total += angka[i];
        }
        return (double) total / angka.length;
    }
}
