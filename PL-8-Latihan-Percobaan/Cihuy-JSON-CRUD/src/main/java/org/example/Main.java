import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.util.Scanner;

public class Main {

    private static final String FILE_NAME = "books.json";
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== MENU CRUD BUKU ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Update Buku");
            System.out.println("4. Hapus Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> updateBook();
                case 4 -> deleteBook();
                case 5 -> System.out.println("Keluar...");
                default -> System.out.println("Pilihan tidak valid.");
            }
        } while (choice != 5);
    }

    // =======================================================
    // READ FILE JSON
    private static JSONArray readFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return new JSONArray();

            BufferedReader reader = new BufferedReader(new FileReader(file));
            StringBuilder jsonText = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                jsonText.append(line);
            }
            reader.close();

            return new JSONArray(jsonText.toString());

        } catch (Exception e) {
            return new JSONArray();
        }
    }

    // WRITE FILE JSON
    private static void writeFile(JSONArray arr) {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);
            writer.write(arr.toString(4)); // pretty print
            writer.close();
        } catch (IOException e) {
            System.out.println("Gagal menulis file.");
        }
    }

    // =======================================================
    // CREATE
    private static void addBook() {
        JSONArray books = readFile();

        System.out.print("Masukkan ID Buku: ");
        String id = input.nextLine();

        System.out.print("Masukkan Judul: ");
        String title = input.nextLine();

        System.out.print("Masukkan Pengarang: ");
        String author = input.nextLine();

        JSONObject newBook = new JSONObject();
        newBook.put("id", id);
        newBook.put("judul", title);
        newBook.put("pengarang", author);

        books.put(newBook);
        writeFile(books);

        System.out.println("Buku berhasil ditambahkan!");
    }

    // =======================================================
    // READ
    private static void viewBooks() {
        JSONArray books = readFile();

        if (books.isEmpty()) {
            System.out.println("Tidak ada data buku.");
            return;
        }

        System.out.println("\n=== DATA BUKU ===");
        for (int i = 0; i < books.length(); i++) {
            JSONObject b = books.getJSONObject(i);
            System.out.println("ID       : " + b.getString("id"));
            System.out.println("Judul    : " + b.getString("judul"));
            System.out.println("Pengarang: " + b.getString("pengarang"));
            System.out.println("==================");
        }
    }

    // =======================================================
    // UPDATE
    private static void updateBook() {
        JSONArray books = readFile();

        System.out.print("Masukkan ID buku yang ingin diupdate: ");
        String id = input.nextLine();

        for (int i = 0; i < books.length(); i++) {
            if (books.getJSONObject(i).getString("id").equals(id)) {

                System.out.print("Judul baru: ");
                String newTitle = input.nextLine();

                System.out.print("Pengarang baru: ");
                String newAuthor = input.nextLine();

                books.getJSONObject(i).put("judul", newTitle);
                books.getJSONObject(i).put("pengarang", newAuthor);

                writeFile(books);
                System.out.println("Buku berhasil diupdate!");
                return;
            }
        }

        System.out.println("ID tidak ditemukan!");
    }

    // =======================================================
    // DELETE
    private static void deleteBook() {
        JSONArray books = readFile();

        System.out.print("Masukkan ID buku yang ingin dihapus: ");
        String id = input.nextLine();

        for (int i = 0; i < books.length(); i++) {
            if (books.getJSONObject(i).getString("id").equals(id)) {
                books.remove(i);
                writeFile(books);
                System.out.println("Buku berhasil dihapus!");
                return;
            }
        }

        System.out.println("ID tidak ditemukan!");
    }
}
