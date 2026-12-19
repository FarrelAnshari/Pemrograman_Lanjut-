// File: NilaiMahasiswaSebelum.java
import java.util.Scanner;

public class NilaiMahasiswaSebelum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nama;
        double tugas, uts, uas, total;
        String grade = "";

        System.out.print("Masukkan nama mahasiswa: ");
        nama = input.nextLine();

        System.out.print("Masukkan nilai tugas: ");
        tugas = input.nextDouble();

        System.out.print("Masukkan nilai UTS: ");
        uts = input.nextDouble();

        System.out.print("Masukkan nilai UAS: ");
        uas = input.nextDouble();

        total = (tugas * 0.3) + (uts * 0.3) + (uas * 0.4);

        if (total >= 85) {
            grade = "A";
        } else if (total >= 70) {
            grade = "B";
        } else if (total >= 55) {
            grade = "C";
        } else if (total >= 40) {
            grade = "D";
        } else {
            grade = "E";
        }

        System.out.println("\n--- Hasil Akhir ---");
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Nilai Akhir    : " + total);
        System.out.println("Grade          : " + grade);
    }
}
