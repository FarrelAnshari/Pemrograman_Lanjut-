import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random acak = new Random();


        int pilihan;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Menghasilkan Bilangan Bulat Acak");
            System.out.println("2. Mengambil Karakter Acak dari String");
            System.out.println("3. Keluar");
            System.out.print("Pilihan: ");
            pilihan = input.nextInt();
            input.nextLine(); // membersihkan newline

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nilai minimum: ");
                    int min = input.nextInt();

                    System.out.print("Masukkan nilai maksimum: ");
                    int max = input.nextInt();

                    if (min > max) {
                        System.out.println("Minimum tidak boleh lebih besar dari maksimum.");
                    } else {
                        int angkaAcak = acak.nextInt((max - min) + 1) + min;
                        System.out.println("Bilangan bulat acak antara " + min + " dan " + max + ": " + angkaAcak);
                    }
                    break;

                case 2:
                    System.out.print("Masukkan sebuah kata/kalimat: ");
                    String teks = input.nextLine();

                    if (teks.length() == 0) {
                        System.out.println("String kosong, tidak bisa mengambil karakter.");
                    } else {
                        int indeksAcak = acak.nextInt(teks.length());
                        char karakterAcak = teks.charAt(indeksAcak);
                        System.out.println("Karakter acak dari string: " + karakterAcak);
                    }
                    break;

                case 3:
                    System.out.println("Keluar dari program.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 3);

        input.close();
    }
}
