import java.util.Scanner;

/**
 * Kelas {@code Mahasiswa} merepresentasikan data nilai akademik seorang mahasiswa
 * beserta perhitungan nilai akhir dan penentuan grade huruf.
 *
 * @author Farrel Maulana Anshari
 * @version 1.0
 */
class Mahasiswa {
    private static final double BOBOT_TUGAS = 0.30;
    private static final double BOBOT_UTS = 0.30;
    private static final double BOBOT_UAS = 0.40;

    private final String nama;
    private final double tugas;
    private final double uts;
    private final double uas;

    /**
     * Membuat objek {@code Mahasiswa} baru dengan komponen nilai lengkap.
     *
     * @param nama  nama lengkap mahasiswa
     * @param tugas nilai tugas (0 - 100)
     * @param uts   nilai Ujian Tengah Semester (0 - 100)
     * @param uas   nilai Ujian Akhir Semester (0 - 100)
     */
    public Mahasiswa(String nama, double tugas, double uts, double uas) {
        this.nama = nama;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }

    /**
     * Mengembalikan nama mahasiswa.
     *
     * @return nama mahasiswa
     */
    public String getNama() {
        return nama;
    }

    /**
     * Menghitung nilai akhir mahasiswa berdasarkan bobot:
     * 30% Tugas, 30% UTS, dan 40% UAS.
     *
     * @return nilai akhir dalam skala 0 - 100
     */
    public double hitungNilaiAkhir() {
        return (tugas * BOBOT_TUGAS) + (uts * BOBOT_UTS) + (uas * BOBOT_UAS);
    }

    /**
     * Menentukan grade huruf berdasarkan nilai akhir mahasiswa.
     *
     * @return grade huruf ({@code A}, {@code B}, {@code C}, {@code D}, atau {@code E})
     */
    public String tentukanGrade() {
        double total = hitungNilaiAkhir();
        if (total >= 85) return "A";
        if (total >= 70) return "B";
        if (total >= 55) return "C";
        if (total >= 40) return "D";
        return "E";
    }

    /**
     * Menampilkan ringkasan nama, nilai akhir terformat dua desimal,
     * dan grade huruf ke konsol.
     */
    public void tampilkanHasil() {
        System.out.println("\n--- Hasil Akhir ---");
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Nilai Akhir    : " + String.format("%.2f", hitungNilaiAkhir()));
        System.out.println("Grade          : " + tentukanGrade());
    }
}

/**
 * Kelas utama {@code NilaiMahasiswaSesudah} sebagai entry point program
 * perhitungan nilai akhir mahasiswa yang telah didokumentasikan dengan JavaDoc.
 *
 * @author Farrel Maulana Anshari
 * @version 1.0
 */
public class NilaiMahasiswaSesudah {

    /**
     * Membaca dan memvalidasi nilai input pengguna agar berada pada rentang 0 hingga 100.
     *
     * @param input     objek {@link Scanner} untuk membaca input konsol
     * @param namaNilai label komponen nilai yang diminta (mis. "tugas", "UTS", "UAS")
     * @return nilai numerik valid dalam rentang 0.0 hingga 100.0
     */
    public static double bacaNilai(Scanner input, String namaNilai) {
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

    /**
     * Titik masuk utama program penghitungan nilai mahasiswa.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = input.nextLine();

            double tugas = bacaNilai(input, "tugas");
            double uts = bacaNilai(input, "UTS");
            double uas = bacaNilai(input, "UAS");

            Mahasiswa mhs = new Mahasiswa(nama, tugas, uts, uas);
            mhs.tampilkanHasil();
        }
    }
}
