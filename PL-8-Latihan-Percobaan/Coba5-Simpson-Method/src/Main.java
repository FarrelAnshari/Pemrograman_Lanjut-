import java.util.Scanner;
import java.util.function.Function;

public class Main {

    public static double simpsonOneThird(double a, double b, int n, Function<Double, Double> f) {
        double h = (b - a) / n;
        double sum = f.apply(a) + f.apply(b);
        for (int i = 1; i < n; i++) {
            double xi = a + i * h;
            sum += (i % 2 == 0) ? 2 * f.apply(xi) : 4 * f.apply(xi);
        }
        return (h / 3) * sum;
    }

    public static double simpsonThreeEighth(double a, double b, int n, Function<Double, Double> f) {
        double h = (b - a) / n;
        double sum = f.apply(a) + f.apply(b);
        for (int i = 1; i < n; i++) {
            double xi = a + i * h;
            sum += (i % 3 == 0) ? 2 * f.apply(xi) : 3 * f.apply(xi);
        }
        return (3 * h / 8) * sum;
    }

    public static double trapezoid(double a, double b, int n, Function<Double, Double> f) {
        double h = (b - a) / n;
        double sum = 0.5 * (f.apply(a) + f.apply(b));
        for (int i = 1; i < n; i++) sum += f.apply(a + i * h);
        return h * sum;
    }

    public static double riemann(double a, double b, int n, Function<Double, Double> f, boolean left) {
        double h = (b - a) / n;
        double sum = 0;
        for (int i = 0; i < n; i++) {
            double x = a + (left ? i : (i + 1)) * h;
            sum += f.apply(x);
        }
        return sum * h;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Pilih metode:");
        System.out.println("1 = Simpson 3/8");
        System.out.println("2 = Simpson 1/3");
        System.out.println("3 = Trapezoid");
        System.out.println("4 = Riemann (Left)");
        int opsi = sc.nextInt();

        System.out.print("Masukkan a: ");
        double a = sc.nextDouble();

        System.out.print("Masukkan b: ");
        double b = sc.nextDouble();

        System.out.print("Masukkan n (jumlah pembagian): ");
        int n = sc.nextInt();

        Function<Double, Double> f = null;

        System.out.println("Pilih fungsi:");
        System.out.println("1 = e^(-x^2)");
        System.out.println("2 = ln(1+x)");
        System.out.println("3 = sin(x)");
        System.out.println("4 = e^x");
        System.out.println("5 = e^(-x)");
        int ff = sc.nextInt();

        switch (ff) {
            case 1 -> f = (x -> Math.exp(-x*x));
            case 2 -> f = (x -> Math.log(1+x));
            case 3 -> f = (x -> Math.sin(x));
            case 4 -> f = (x -> Math.exp(x));
            case 5 -> f = (x -> Math.exp(-x));
        }

        double hasil = switch (opsi) {
            case 1 -> simpsonThreeEighth(a, b, n, f);
            case 2 -> simpsonOneThird(a, b, n, f);
            case 3 -> trapezoid(a, b, n, f);
            case 4 -> riemann(a, b, n, f, true);
            default -> 0;
        };

        System.out.println("Hasil = " + hasil);
    }
}
