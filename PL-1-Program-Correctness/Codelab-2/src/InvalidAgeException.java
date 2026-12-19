/**
 * Custom exception untuk menangani input usia yang tidak valid.
 */
public class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}
