import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static String tentukanStatus(int nilai) {
        if (nilai < 0 || nilai > 100) {
            throw new IllegalArgumentException("Nilai ujian harus berada pada rentang 0 - 100.");
        }
        return (nilai >= 60) ? "Lulus" : "Tidak Lulus";
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = input.nextLine().trim();
            if (nama.isEmpty()) {
                throw new IllegalArgumentException("Nama mahasiswa tidak boleh kosong.");
            }

            System.out.print("Masukkan nilai ujian akhir: ");
            int nilai = input.nextInt();

            String status = tentukanStatus(nilai);

            System.out.println("\nHasil:");
            System.out.println("Nama   : " + nama);
            System.out.println("Nilai  : " + nilai);
            System.out.println("Status : " + status);
        } catch (InputMismatchException e) {
            System.out.println("Error: Nilai ujian harus berupa bilangan bulat.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
