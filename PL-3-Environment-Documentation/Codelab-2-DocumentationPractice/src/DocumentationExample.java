/**
 * Kelas {@code DocumentationExample} mendemonstrasikan penggunaan komentar inline
 * dan pemanggilan kelas {@link Calculator} yang telah terdokumentasi dengan JavaDoc.
 */
public class DocumentationExample {
    public static void main(String[] args) {
        String kalimat1 = "Saya mahasiswa Informatika"; // kalimat 1
        String kalimat2 = "sedang belajar JavaDoc.";   // kalimat 2
        System.out.println("Berikut : " + kalimat1 + " " + kalimat2); // menampilkan semua kalimat

        Calculator calc = new Calculator(20, 5);
        System.out.println("Penjumlahan : " + calc.add());
        System.out.println("Pengurangan : " + calc.subtract());
        System.out.println("Perkalian   : " + calc.multiply());
        System.out.println("Pembagian   : " + calc.divide());
    }
}
