/**
 * Modul 1 - Codelab 1: Mencari nama terpanjang dalam sebuah array nama.
 * Perbaikan dari versi awal:
 * 1. Validasi jika array null atau kosong agar tidak memicu NullPointerException / ArrayIndexOutOfBoundsException.
 * 2. Penanganan elemen null di dalam array agar tidak memicu NullPointerException saat memanggil length().
 * 3. Iterasi dimulai dengan membandingkan elemen setelah inisialisasi elemen non-null pertama.
 */
public class Codelab1 {

    public static void main(String[] args) {
        String[] nama = {"Adi", "Budi", "Cahyo", "Diana", "Eva"};
        String namaTerpanjang = cariNamaTerpanjang(nama);
        System.out.println("Nama terpanjang adalah: " + namaTerpanjang);
    }

    public static String cariNamaTerpanjang(String[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array nama tidak boleh null atau kosong.");
        }

        String namaMax = null;
        for (int i = 0; i < array.length; i++) {
            String nama = array[i];
            if (nama == null) {
                continue;
            }
            if (namaMax == null || nama.length() > namaMax.length()) {
                namaMax = nama;
            }
        }

        if (namaMax == null) {
            throw new IllegalArgumentException("Semua elemen array bernilai null.");
        }

        return namaMax;
    }
}
