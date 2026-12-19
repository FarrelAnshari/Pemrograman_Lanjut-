#  Program Nilai Mahasiswa (Setelah Refactoring)

File ini merupakan versi **refactor (perbaikan struktur kode)** dari program `NilaiMahasiswaSebelum.java`.  
Tujuan refactoring adalah membuat kode lebih **bersih, terstruktur, dan mudah dipelihara** tanpa mengubah fungsi utamanya.

---

##  Deskripsi Program

Program menghitung **nilai akhir mahasiswa** berdasarkan:
- Nilai Tugas (30%)
- Nilai UTS (30%)
- Nilai UAS (40%)

Hasil akhirnya berupa **nilai akhir dan grade huruf (A–E)**.  
Versi ini telah di-refactor dengan menerapkan prinsip **OOP (Object-Oriented Programming)** seperti *Encapsulation* dan *Class Separation*.

---

## Refactoring yang Diterapkan

| Refactor | Deskripsi |
|-----------|------------|
| **1. Extract Class** | Logika perhitungan dan tampilan hasil dipisahkan ke kelas `Mahasiswa`. |
| **2. Encapsulation** | Atribut `nama`, `tugas`, `uts`, dan `uas` dibuat `private` untuk keamanan data. |
| **3. Constructor** | Ditambahkan konstruktor untuk inisialisasi data mahasiswa. |
| **4. Method Reuse** | Menambahkan metode `bacaNilai()` agar tidak mengulang kode input. |
| **5. Improve Output Formatting** | Nilai akhir diformat dua angka di belakang koma menggunakan `String.format("%.2f")`. |
| **6. Input Validation** | Program memastikan nilai berada antara 0–100. |

---

##  Kode Program

```java
// File: NilaiMahasiswaSesudah.java
import java.util.Scanner;

class Mahasiswa {
    private String nama;
    private double tugas;
    private double uts;
    private double uas;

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

        double tugas = bacaNilai(input, "tugas");
        double uts = bacaNilai(input, "UTS");
        double uas = bacaNilai(input, "UAS");

        Mahasiswa mhs = new Mahasiswa(nama, tugas, uts, uas);
        mhs.tampilkanHasil();
    }
}
