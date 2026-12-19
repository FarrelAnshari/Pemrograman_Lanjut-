# Tugas 1 - Aplikasi Nota Pemesanan Makanan Restoran

Aplikasi konsol Java untuk mencatat pesanan pelanggan restoran dan mencetak nota pembayaran secara otomatis (subtotal, diskon, pajak 10%, dan service charge 5%).

## Pemanfaatan Fitur IDE (Modul 3)

1. **Autocomplete IntelliJ IDEA**:
   - `psvm` + Tab untuk deklarasi `main`
   - `sout` + Tab untuk `System.out.println(...)`
   - `fori` / `iter` + Tab untuk iterasi daftar menu dan item pesanan
   - `psf` + Tab untuk konstanta `TAX_RATE`, `SERVICE_CHARGE_RATE`, `DISCOUNT_THRESHOLD`, dan `DISCOUNT_RATE`
2. **Custom Live Template** (`rumustotal`):
   Template dibuat pada **Settings > Editor > Live Templates** untuk mempercepat penulisan rumus perhitungan total nota:
   ```java
   double afterDiscount = calculateSubtotal() - calculateDiscount();
   return afterDiscount + (afterDiscount * TAX_RATE) + (afterDiscount * SERVICE_CHARGE_RATE);
   ```

## Cara Menjalankan

```bash
javac src/*.java
java -cp src Main
```
