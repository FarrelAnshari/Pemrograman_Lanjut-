/**
 * Merepresentasikan data nilai akademik mahasiswa.
 *
 * @author Farrel Maulana Anshari
 * @version 2.0
 */
public class Mahasiswa {
    private static final double BOBOT_TUGAS = 0.30;
    private static final double BOBOT_UTS = 0.30;
    private static final double BOBOT_UAS = 0.40;

    private final String nama;
    private final double tugas;
    private final double uts;
    private final double uas;

    /**
     * Membuat instance {@code Mahasiswa}.
     *
     * @param nama  nama mahasiswa
     * @param tugas nilai tugas (0 - 100)
     * @param uts   nilai UTS (0 - 100)
     * @param uas   nilai UAS (0 - 100)
     */
    public Mahasiswa(String nama, double tugas, double uts, double uas) {
        this.nama = nama;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }

    public String getNama() {
        return nama;
    }

    public double hitungNilaiAkhir() {
        return (tugas * BOBOT_TUGAS) + (uts * BOBOT_UTS) + (uas * BOBOT_UAS);
    }

    public String tentukanGrade() {
        double total = hitungNilaiAkhir();
        if (total >= 85) return "A";
        if (total >= 70) return "B";
        if (total >= 55) return "C";
        if (total >= 40) return "D";
        return "E";
    }
}
