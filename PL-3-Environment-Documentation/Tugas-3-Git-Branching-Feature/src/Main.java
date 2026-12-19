import java.util.Scanner;

/**
 * Entry point awal program Nilai Mahasiswa (base branch sebelum penambahan fitur).
 */
public class Main {

    public static double bacaNilai(Scanner input, String label) {
        double nilai;
        do {
            System.out.print("Masukkan nilai " + label + " (0-100): ");
            nilai = input.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai harus berada pada rentang 0 - 100.");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = input.nextLine();
            double tugas = bacaNilai(input, "Tugas");
            double uts = bacaNilai(input, "UTS");
            double uas = bacaNilai(input, "UAS");

            Mahasiswa mhs = new Mahasiswa(nama, tugas, uts, uas);
            System.out.printf("Nama: %s | Nilai Akhir: %.2f | Grade: %s%n",
                    mhs.getNama(), mhs.hitungNilaiAkhir(), mhs.tentukanGrade());
        }
    }
}
