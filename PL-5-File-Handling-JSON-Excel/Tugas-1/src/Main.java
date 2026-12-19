import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Scanner;

// =========================================
// Class Book
// =========================================
class Book {
    int nomor;
    String judul;
    String pengarang;

    public Book(int nomor, String judul, String pengarang) {
        this.nomor = nomor;
        this.judul = judul;
        this.pengarang = pengarang;
    }
}

// =========================================
// Main Program
// =========================================
public class Main {

    static ArrayList<Book> books = new ArrayList<>();
    static final String FILE_NAME = "books.json";
    static Gson gson = new GsonBuilder().setPrettyPrinting().create();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        loadData();

        while (true) {
            System.out.println("\n===== MENU PERPUSTAKAAN =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Update Buku");
            System.out.println("4. Hapus Buku");
            System.out.println("5. Exit");
            System.out.print("Pilih menu (1/2/3/4/5): ");

            int pilih = input.nextInt();
            input.nextLine(); // clear buffer

            switch (pilih) {
                case 1 -> tambahBuku();
                case 2 -> tampilkanBuku();
                case 3 -> updateBuku();
                case 4 -> hapusBuku();
                case 5 -> {
                    simpanData();
                    System.out.println("Program selesai.");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid!");
            }
        }
    }

    // =========================================
    // LOAD DATA DARI JSON
    // =========================================
    static void loadData() {
        try {
            FileReader reader = new FileReader(FILE_NAME);
            Type type = new TypeToken<ArrayList<Book>>() {}.getType();
            books = gson.fromJson(reader, type);
            reader.close();

            if (books == null) books = new ArrayList<>();
        } catch (Exception e) {
            books = new ArrayList<>(); // File belum ada
        }
    }

    // =========================================
    // SAVE DATA KE JSON
    // =========================================
    static void simpanData() {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);
            gson.toJson(books, writer);
            writer.close();
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data!");
        }
    }

    // =========================================
    // TAMBAH BUKU
    // =========================================
    static void tambahBuku() {
        System.out.print("Masukkan judul: ");
        String judul = input.nextLine();

        System.out.print("Masukkan pengarang: ");
        String pengarang = input.nextLine();

        int nomor = books.size() + 1;

        books.add(new Book(nomor, judul, pengarang));
        simpanData();

        System.out.println("Buku berhasil ditambahkan!");
    }

    // =========================================
    // TAMPILKAN BUKU
    // =========================================
    static void tampilkanBuku() {
        System.out.println("\n===== DAFTAR BUKU =====");
        if (books.isEmpty()) {
            System.out.println("Tidak ada buku.");
            return;
        }

        for (Book b : books) {
            System.out.println(b.nomor + ". " + b.judul + " - " + b.pengarang);
        }
    }

    // =========================================
    // UPDATE BUKU
    // =========================================
    static void updateBuku() {
        tampilkanBuku();

        System.out.print("Masukkan nomor buku yang ingin diupdate: ");
        int no = input.nextInt();
        input.nextLine();

        if (no < 1 || no > books.size()) {
            System.out.println("Nomor tidak valid!");
            return;
        }

        System.out.print("Judul baru: ");
        String judulBaru = input.nextLine();

        System.out.print("Pengarang baru: ");
        String pengarangBaru = input.nextLine();

        books.get(no - 1).judul = judulBaru;
        books.get(no - 1).pengarang = pengarangBaru;

        simpanData();

        System.out.println("Buku berhasil diupdate!");
    }

    // =========================================
    // HAPUS BUKU
    // =========================================
    static void hapusBuku() {
        tampilkanBuku();

        System.out.print("Masukkan nomor buku yang ingin dihapus: ");
        int no = input.nextInt();
        input.nextLine();

        if (no < 1 || no > books.size()) {
            System.out.println("Nomor tidak valid!");
            return;
        }

        books.remove(no - 1);

        // Reset nomor urut
        for (int i = 0; i < books.size(); i++) {
            books.get(i).nomor = i + 1;
        }

        simpanData();
        System.out.println("Buku berhasil dihapus!");
    }
}
