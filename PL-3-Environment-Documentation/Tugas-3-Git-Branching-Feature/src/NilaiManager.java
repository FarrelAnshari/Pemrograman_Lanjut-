import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Mengelola kumpulan data nilai mahasiswa beserta statistik kelas dan peringkat.
 */
public class NilaiManager {
    private final List<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    public void tambahMahasiswa(Mahasiswa mahasiswa) {
        daftarMahasiswa.add(mahasiswa);
    }

    public List<Mahasiswa> getDaftarMahasiswa() {
        return daftarMahasiswa;
    }

    public double hitungRataRataKelas() {
        if (daftarMahasiswa.isEmpty()) return 0.0;
        double total = 0.0;
        for (Mahasiswa m : daftarMahasiswa) {
            total += m.hitungNilaiAkhir();
        }
        return total / daftarMahasiswa.size();
    }

    public Mahasiswa getMahasiswaTerbaik() {
        return daftarMahasiswa.stream()
                .max(Comparator.comparingDouble(Mahasiswa::hitungNilaiAkhir))
                .orElse(null);
    }

    public Mahasiswa getMahasiswaTerendah() {
        return daftarMahasiswa.stream()
                .min(Comparator.comparingDouble(Mahasiswa::hitungNilaiAkhir))
                .orElse(null);
    }

    public List<Mahasiswa> getRanking() {
        List<Mahasiswa> sorted = new ArrayList<>(daftarMahasiswa);
        sorted.sort(Comparator.comparingDouble(Mahasiswa::hitungNilaiAkhir).reversed());
        return sorted;
    }

    public void tampilkanTabelNilai() {
        if (daftarMahasiswa.isEmpty()) {
            System.out.println("Belum ada data mahasiswa.");
            return;
        }
        System.out.println("\n====================================================");
        System.out.printf("%-4s %-22s %12s %8s%n", "Rank", "Nama Mahasiswa", "Nilai Akhir", "Grade");
        System.out.println("====================================================");
        List<Mahasiswa> ranking = getRanking();
        for (int i = 0; i < ranking.size(); i++) {
            Mahasiswa m = ranking.get(i);
            System.out.printf("%-4d %-22s %12.2f %8s%n",
                    (i + 1), m.getNama(), m.hitungNilaiAkhir(), m.tentukanGrade());
        }
        System.out.println("====================================================");
    }

    public void tampilkanStatistik() {
        if (daftarMahasiswa.isEmpty()) return;
        Mahasiswa terbaik = getMahasiswaTerbaik();
        Mahasiswa terendah = getMahasiswaTerendah();
        System.out.println("\n--- Statistik Kelas ---");
        System.out.printf("Rata-rata Kelas : %.2f%n", hitungRataRataKelas());
        if (terbaik != null) {
            System.out.printf("Nilai Tertinggi : %.2f (%s)%n", terbaik.hitungNilaiAkhir(), terbaik.getNama());
        }
        if (terendah != null) {
            System.out.printf("Nilai Terendah  : %.2f (%s)%n", terendah.hitungNilaiAkhir(), terendah.getNama());
        }
    }

    public void eksporLaporan(String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("=== LAPORAN NILAI MAHASISWA ===");
            int rank = 1;
            for (Mahasiswa m : getRanking()) {
                writer.printf("%d. %s - Nilai Akhir: %.2f (Grade: %s)%n",
                        rank++, m.getNama(), m.hitungNilaiAkhir(), m.tentukanGrade());
            }
            writer.printf("%nRata-rata Kelas: %.2f%n", hitungRataRataKelas());
            System.out.println("Laporan berhasil diekspor ke: " + filePath);
        } catch (IOException e) {
            System.out.println("Gagal mengekspor laporan: " + e.getMessage());
        }
    }
}
