import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Mengelola daftar pesanan restoran, perhitungan subtotal, diskon, pajak, service charge,
 * serta mencetak nota pemesanan makanan secara terstruktur.
 */
public class RestaurantOrder {
    public static final double TAX_RATE = 0.10;
    public static final double SERVICE_CHARGE_RATE = 0.05;
    public static final double DISCOUNT_THRESHOLD = 100_000.0;
    public static final double DISCOUNT_RATE = 0.10;

    private final String customerName;
    private final int tableNumber;
    private final List<OrderItem> items = new ArrayList<>();

    public RestaurantOrder(String customerName, int tableNumber) {
        this.customerName = customerName;
        this.tableNumber = tableNumber;
    }

    public void addItem(MenuItem menuItem, int quantity) {
        items.add(new OrderItem(menuItem, quantity));
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public double calculateSubtotal() {
        double subtotal = 0.0;
        for (OrderItem item : items) {
            subtotal += item.getSubtotal();
        }
        return subtotal;
    }

    // Blok rumus perhitungan menggunakan Custom Live Template (abbreviation: rumustotal)
    public double calculateDiscount() {
        double subtotal = calculateSubtotal();
        return (subtotal >= DISCOUNT_THRESHOLD) ? subtotal * DISCOUNT_RATE : 0.0;
    }

    public double calculateTax() {
        double afterDiscount = calculateSubtotal() - calculateDiscount();
        return afterDiscount * TAX_RATE;
    }

    public double calculateServiceCharge() {
        double afterDiscount = calculateSubtotal() - calculateDiscount();
        return afterDiscount * SERVICE_CHARGE_RATE;
    }

    public double calculateGrandTotal() {
        double afterDiscount = calculateSubtotal() - calculateDiscount();
        return afterDiscount + calculateTax() + calculateServiceCharge();
    }

    public void printReceipt() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
        System.out.println("\n================================================");
        System.out.println("              WARUNG NUSANTARA UMM              ");
        System.out.println("             NOTA PEMESANAN MAKANAN             ");
        System.out.println("================================================");
        System.out.println("Pelanggan : " + customerName);
        System.out.println("No. Meja  : " + tableNumber);
        System.out.println("Waktu     : " + timestamp);
        System.out.println("------------------------------------------------");
        System.out.printf("%-22s %4s %18s%n", "Menu", "Qty", "Subtotal");
        System.out.println("------------------------------------------------");
        for (OrderItem item : items) {
            System.out.printf("%-22s %4d   Rp %13,.0f%n",
                    item.getMenuItem().getName(),
                    item.getQuantity(),
                    item.getSubtotal());
        }
        System.out.println("------------------------------------------------");
        System.out.printf("%-27s   Rp %13,.0f%n", "Subtotal", calculateSubtotal());
        System.out.printf("%-27s - Rp %13,.0f%n", "Diskon (10% >= 100rb)", calculateDiscount());
        System.out.printf("%-27s   Rp %13,.0f%n", "Pajak Restoran (10%)", calculateTax());
        System.out.printf("%-27s   Rp %13,.0f%n", "Service Charge (5%)", calculateServiceCharge());
        System.out.println("================================================");
        System.out.printf("%-27s   Rp %13,.0f%n", "TOTAL BAYAR", calculateGrandTotal());
        System.out.println("================================================");
        System.out.println("     Terima kasih atas kunjungan Anda!          ");
    }
}
