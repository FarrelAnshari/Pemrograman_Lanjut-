import java.util.Scanner;

/**
 * Entry point program Nilai Mahasiswa dengan dukungan input banyak mahasiswa.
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
        NilaiManager manager = new NilaiManager();
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Masukkan jumlah mahasiswa: ");
            int jumlah = input.nextInt();
            input.nextLine();

            for (int i = 0; i < jumlah; i++) {
                System.out.println("\n--- Mahasiswa ke-" + (i + 1) + " ---");
                System.out.print("Nama mahasiswa: ");
                String nama = input.nextLine();
                double tugas = bacaNilai(input, "Tugas");
                double uts = bacaNilai(input, "UTS");
                double uas = bacaNilai(input, "UAS");
                input.nextLine();

                manager.tambahMahasiswa(new Mahasiswa(nama, tugas, uts, uas));
            }

            manager.tampilkanTabelNilai();
            manager.tampilkanStatistik();
            manager.eksporLaporan("laporan_nilai.txt");
        }
    }
}
