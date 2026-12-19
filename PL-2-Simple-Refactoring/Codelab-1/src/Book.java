public class Book {
    private String title;
    private String author;
    private int stock;
    private double price;

    // Konstanta diskon (Introduce Constant)
    public static final double DISCOUNT_RATE = 0.1;

    // Getter dan Setter (Encapsulate Field)
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    // Metode untuk menghitung diskon (Extract Method)
    public double calculateDiscount() {
        return price - (price * DISCOUNT_RATE);
    }

    // Menyesuaikan stok buku
    public void adjustStock(int adjustment) {
        stock += adjustment;
        System.out.println("Stock adjusted.");
        System.out.println("Current stock: " + stock);
    }

    // Menampilkan informasi buku
    public void displayInfo() {
        System.out.println("Judul Buku  : " + title);
        System.out.println("Penulis     : " + author);
        System.out.println("Stok        : " + stock);
        System.out.println("Harga Asli  : " + price);
        System.out.println("Harga Diskon: " + calculateDiscount());
    }
}