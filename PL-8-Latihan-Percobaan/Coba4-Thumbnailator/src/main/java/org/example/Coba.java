import net.coobird.thumbnailator.Thumbnails;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class Coba {
    public static void main(String[] args) {
        try {
            // Lokasi gambar asli
            File inputImage = new File("D:/Kuliah Farrel/Matkul Semester 3/Pemrograman Lanjut/Pitcure Modul 5/image.jpg");

            // Folder output
            File outputFolder = new File("D:/Kuliah Farrel/Matkul Semester 3/Pemrograman Lanjut/Pitcure Modul 5/output");
            if (!outputFolder.exists()) outputFolder.mkdir();

            // 1. Resize ke 200x200 → resized_image.jpg
            File resizedImage = new File(outputFolder, "resized_image.jpg");
            Thumbnails.of(inputImage)
                    .size(200, 200)
                    .toFile(resizedImage);

            System.out.println("1. Gambar berhasil di-resize → resized_image.jpg");

            // 2. Copy gambar → copied_image.jpg
            File copiedImage = new File(outputFolder, "copied_image.jpg");
            Files.copy(resizedImage.toPath(), copiedImage.toPath(), StandardCopyOption.REPLACE_EXISTING);

            System.out.println("2. Gambar berhasil disalin → copied_image.jpg");

            // 3. Pindahkan gambar copy ke folder baru
            File movedFolder = new File(outputFolder, "moved");
            if (!movedFolder.exists()) movedFolder.mkdir();

            File movedImage = new File(movedFolder, "copied_image.jpg");
            Files.move(copiedImage.toPath(), movedImage.toPath(), StandardCopyOption.REPLACE_EXISTING);

            System.out.println("3. Salinan dipindahkan → folder /moved");

            // 4. Ubah format JPG → PNG → image_converted.png
            File pngImage = new File(outputFolder, "image_converted.png");
            Thumbnails.of(movedImage)
                    .scale(1)
                    .outputFormat("png")
                    .toFile(pngImage);

            System.out.println("4. Format gambar diubah ke PNG → image_converted.png");

            System.out.println("\n=== Semua proses selesai ===");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
