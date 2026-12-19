import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Modul 1 - Codelab 2: Validasi input usia (0 < usia < 120)
 * menggunakan custom exception InvalidAgeException.
 */
public class Main {

    public static void validateAge(int age) throws InvalidAgeException {
        if (age <= 0 || age >= 120) {
            throw new InvalidAgeException(
                    "Usia tidak valid (" + age + "). Usia harus lebih besar dari 0 dan kurang dari 120."
            );
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Masukkan usia Anda: ");
            int age = scanner.nextInt();
            validateAge(age);
            System.out.println("Usia valid: " + age + " tahun.");
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Input harus berupa bilangan bulat.");
        }
    }
}
