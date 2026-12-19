import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Currency;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws ParseException {

        Scanner input = new Scanner(System.in);

        // Input uang
        System.out.print("Masukkan jumlah uang: ");
        double Jumlah = input.nextDouble();
        input.nextLine();


        System.out.print("Masukkan tanggal (dd-MM-yyyy): ");
        String tglInput = input.nextLine();
        Date tanggal = new SimpleDateFormat("dd-MM-yyyy").parse(tglInput);

        // Daftar minimal 3 Locale
        Locale[] locales = {
                new Locale("id", "ID"),   // Indonesia
                new Locale("ja", "JP"),   // Jepang
                new Locale("en", "US"),    // USA
                new Locale("ko","KR"),  // korea
                new Locale("de", "DE"), // jerman
        };

        System.out.println();

        for (Locale locale : locales) {
            tampilkanFormat(locale, Jumlah, tanggal);
            System.out.println();
        }
    }


    public static void tampilkanFormat(Locale locale, double amount, Date tanggal) {

        Currency currency = Currency.getInstance(locale);
        NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
        DateFormat dateFormat = DateFormat.getDateInstance(DateFormat.LONG, locale);

        System.out.println("=== Locale: " + locale.toString() + " ===");
        System.out.println("Country: " + locale.getDisplayCountry());
        System.out.println("Currency Code: " + currency.getCurrencyCode());
        System.out.println("Currency Symbol: " + currency.getSymbol(locale));
        System.out.println("Formatted currency: " + numberFormat.format(amount));
        System.out.println("Formatted date: " + dateFormat.format(tanggal));
    }
}
