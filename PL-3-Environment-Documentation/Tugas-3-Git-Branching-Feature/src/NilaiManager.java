import java.util.ArrayList;
import java.util.List;

/**
 * Mengelola kumpulan data nilai mahasiswa.
 */
public class NilaiManager {
    private final List<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    public void tambahMahasiswa(Mahasiswa mahasiswa) {
        daftarMahasiswa.add(mahasiswa);
    }

    public List<Mahasiswa> getDaftarMahasiswa() {
        return daftarMahasiswa;
    }

    public void tampilkanTabelNilai() {
        if (daftarMahasiswa.isEmpty()) {
            System.out.println("Belum ada data mahasiswa.");
            return;
        }
        System.out.println("\n====================================================");
        System.out.printf("%-4s %-22s %12s %8s%n", "No", "Nama Mahasiswa", "Nilai Akhir", "Grade");
        System.out.println("====================================================");
        for (int i = 0; i < daftarMahasiswa.size(); i++) {
            Mahasiswa m = daftarMahasiswa.get(i);
            System.out.printf("%-4d %-22s %12.2f %8s%n",
                    (i + 1), m.getNama(), m.hitungNilaiAkhir(), m.tentukanGrade());
        }
        System.out.println("====================================================");
    }
}
