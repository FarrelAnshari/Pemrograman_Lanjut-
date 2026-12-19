// Main.java
public class Main {
    public static void main(String[] args) {
        // Membuat objek buku
        Book book = new Book();
        book.setTitle("Harry Potter");
        book.setAuthor("J.K Rowling");
        book.setPrice(100000);
        book.setStock(10);

        // Membuat objek perpustakaan dan menambahkan buku
        Library library = new Library();
        library.setLocation("Perpustakaan Utama Kota");
        library.setBook(book);

        // Menampilkan informasi buku dan perpustakaan
        System.out.println("=== Informasi Buku ===");
        book.displayInfo();
        System.out.println("======================");
        System.out.println("Lokasi Perpustakaan: " + library.getLocation());
    }
}