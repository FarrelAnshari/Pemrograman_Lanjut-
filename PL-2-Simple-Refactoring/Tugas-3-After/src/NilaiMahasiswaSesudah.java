// File: NilaiMahasiswaSesudah.java
import java.util.Scanner;

/**
 *
 */
// REFACTOR 1: Extract Class → pisahkan logika ke kelas Mahasiswa
class Mahasiswa {
    // REFACTOR 3: Encapsulation → ubah atribut menjadi private
    private String nama;
    private double tugas;
    private double uts;
    private double uas;

    // REFACTOR 3: Tambahkan konstruktor untuk inisialisasi data
    public Mahasiswa(String nama, double tugas, double uts, double uas) {
        this.nama = nama;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }


    public double hitungNilaiAkhir() {
        return (tugas * 0.3) + (uts * 0.3) + (uas * 0.4);
    }


    public String tentukanGrade() {
        double total = hitungNilaiAkhir();
        if (total >= 85) return "A";
        if (total >= 70) return "B";
        if (total >= 55) return "C";
        if (total >= 40) return "D";
        return "E";

    }

    // REFACTOR 6: Improve Output Formatting → tambah String.format("%.2f")
    public void tampilkanHasil() {
        System.out.println("\n--- Hasil Akhir ---");
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Nilai Akhir    : " + String.format("%.2f", hitungNilaiAkhir()));
        System.out.println("Grade          : " + tentukanGrade());
    }
}

public class NilaiMahasiswaSesudah {


    private static double bacaNilai(Scanner input, String namaNilai) {
        double nilai;
        do {
            System.out.print("Masukkan nilai " + namaNilai + ": ");
            nilai = input.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai harus antara 0 - 100!");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = input.nextLine();

        // REFACTOR 4: Gunakan metode bacaNilai() agar tidak mengulang kode
        double tugas = bacaNilai(input, "tugas");
        double uts = bacaNilai(input, "UTS");
        double uas = bacaNilai(input, "UAS");

        // REFACTOR 1: Gunakan kelas Mahasiswa untuk menyimpan dan memproses data
        Mahasiswa mhs = new Mahasiswa(nama, tugas, uts, uas);
        mhs.tampilkanHasil();
    }
}
