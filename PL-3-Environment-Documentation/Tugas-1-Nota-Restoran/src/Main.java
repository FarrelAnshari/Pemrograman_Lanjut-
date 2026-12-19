import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Modul 3 - Tugas 1: Aplikasi Nota Pemesanan Makanan Restoran.
 */
public class Main {
    private static final List<MenuItem> MENU_LIST = List.of(
            new MenuItem("M01", "Nasi Goreng Spesial", "Makanan", 28000),
            new MenuItem("M02", "Ayam Bakar Madu", "Makanan", 35000),
            new MenuItem("M03", "Mie Ayam Bakso", "Makanan", 22000),
            new MenuItem("M04", "Soto Ayam Lamongan", "Makanan", 25000),
            new MenuItem("D01", "Es Teh Manis", "Minuman", 6000),
            new MenuItem("D02", "Jus Alpukat", "Minuman", 15000)
    );

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== SISTEM PEMESANAN RESTORAN ===");
            System.out.print("Nama Pelanggan : ");
            String customerName = scanner.nextLine().trim();
            if (customerName.isEmpty()) {
                customerName = "Tamu";
            }

            System.out.print("Nomor Meja     : ");
            int tableNumber = scanner.nextInt();

            RestaurantOrder order = new RestaurantOrder(customerName, tableNumber);

            while (true) {
                tampilkanMenu();
                System.out.print("Pilih nomor menu (0 untuk cetak nota): ");
                int pilihan = scanner.nextInt();
                if (pilihan == 0) {
                    break;
                }
                if (pilihan < 1 || pilihan > MENU_LIST.size()) {
                    System.out.println("Pilihan menu tidak tersedia.");
                    continue;
                }

                System.out.print("Jumlah porsi: ");
                int qty = scanner.nextInt();
                if (qty <= 0) {
                    System.out.println("Jumlah harus lebih dari 0.");
                    continue;
                }

                MenuItem selected = MENU_LIST.get(pilihan - 1);
                order.addItem(selected, qty);
                System.out.println("Ditambahkan: " + selected.getName() + " x" + qty);
            }

            if (order.isEmpty()) {
                System.out.println("Belum ada pesanan yang dimasukkan.");
            } else {
                order.printReceipt();
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Input angka tidak valid.");
        }
    }

    private static void tampilkanMenu() {
        System.out.println("\n--- DAFTAR MENU ---");
        for (int i = 0; i < MENU_LIST.size(); i++) {
            MenuItem item = MENU_LIST.get(i);
            System.out.printf("%d. [%-3s] %-22s (%-7s) - Rp %,.0f%n",
                    (i + 1), item.getCode(), item.getName(), item.getCategory(), item.getPrice());
        }
    }
}
