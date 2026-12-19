import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Film {
    private String judul;
    private int tahun;

    public Film(String judul, int tahun) {
        this.judul = judul;
        this.tahun = tahun;
    }

    public String getJudul() {
        return judul;
    }

    public int getTahun() {
        return tahun;
    }

    @Override
    public String toString() {
        return "Judul: " + judul + ", Tahun: " + tahun;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Film> daftarFilm = new ArrayList<>();
        Scanner input = new Scanner(System.in);

        int pilihan;

        do {
            System.out.println("\n=== Menu Manajemen Film ===");
            System.out.println("1. Tambah Film Baru");
            System.out.println("2. Urutkan Berdasarkan Nama Film (A-Z)");
            System.out.println("3. Urutkan Berdasarkan Tahun (Ascending)");
            System.out.println("4. Keluar Program");
            System.out.print("Masukkan pilihan (1-4): ");
            pilihan = input.nextInt();
            input.nextLine(); // buffer

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan judul film: ");
                    String judul = input.nextLine();
                    System.out.print("Masukkan tahun rilis: ");
                    int tahun = input.nextInt();
                    daftarFilm.add(new Film(judul, tahun));
                    System.out.println("Film berhasil ditambahkan.");
                    break;

                case 2:
                    Collections.sort(daftarFilm, Comparator.comparing(Film::getJudul));
                    System.out.println("\n=== Daftar Film (Urut Nama A-Z) ===");
                    for (Film f : daftarFilm) {
                        System.out.println(f);
                    }
                    break;

                case 3:
                    Collections.sort(daftarFilm, Comparator.comparing(Film::getTahun));
                    System.out.println("\n=== Daftar Film (Urut Tahun Ascending) ===");
                    for (Film f : daftarFilm) {
                        System.out.println(f);
                    }
                    break;

                case 4:
                    System.out.println("Keluar dari program.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 4);

        input.close();
    }
}
