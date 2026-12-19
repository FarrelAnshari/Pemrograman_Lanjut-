/**
 * Kelas {@code Calculator} menyediakan operasi aritmetika dasar
 * untuk mendemonstrasikan penulisan dokumentasi JavaDoc standar.
 *
 * @author Farrel Maulana Anshari
 * @version 1.0
 */
public class Calculator {
    private int x;
    private int y;

    /**
     * Membuat objek {@code Calculator} dengan dua operand bilangan bulat.
     *
     * @param x nilai operand pertama
     * @param y nilai operand kedua
     */
    public Calculator(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Mendapatkan nilai {@code x}.
     *
     * @return nilai operand pertama {@code x}
     */
    public int getX() {
        return x;
    }

    /**
     * Mendapatkan nilai {@code y}.
     *
     * @return nilai operand kedua {@code y}
     */
    public int getY() {
        return y;
    }

    /**
     * Menjumlahkan nilai {@code x} dan {@code y}.
     *
     * @return hasil penjumlahan {@code x + y}
     */
    public int add() {
        return x + y;
    }

    /**
     * Mengurangkan nilai {@code y} dari {@code x}.
     *
     * @return hasil pengurangan {@code x - y}
     */
    public int subtract() {
        return x - y;
    }

    /**
     * Mengalikan nilai {@code x} dan {@code y}.
     *
     * @return hasil perkalian {@code x * y}
     */
    public int multiply() {
        return x * y;
    }

    /**
     * Membagi nilai {@code x} dengan {@code y}.
     *
     * @return hasil pembagian {@code x / y}
     * @throws IllegalArgumentException jika {@code y == 0}
     */
    public double divide() {
        if (y == 0) {
            throw new IllegalArgumentException("Pembagi (y) tidak boleh nol.");
        }
        return (double) x / y;
    }
}
