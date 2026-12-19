from PIL import Image
import shutil
import os

def main():
    # --- PENGATURAN ---
    nama_folder = "Gambar"
    path_sumber = os.path.join(nama_folder, "image.jpg")

    # Cek file dulu
    if not os.path.exists(path_sumber):
        print(f"Error: File {path_sumber} tidak ditemukan.")
        return

    try:
        with Image.open(path_sumber) as img:
            img_resized = img.resize((200, 200))

            path_resize = os.path.join(nama_folder, "resized_image.jpg")
            img_resized.save(path_resize)

            print("Gambar berhasil disimpan sebagai resized_image.jpg")

        temp_file = "temp_copy.jpg"
        shutil.copy(path_resize, temp_file)


        path_copy = os.path.join(nama_folder, "copied_image.jpg")
        shutil.move(temp_file, path_copy)
        # Output teks sesuai permintaan
        print("Salinan gambar berhasil dibuat dengan nama copied_image.jpg")

        path_png = os.path.join(nama_folder, "image_converted.png")

        with Image.open(path_copy) as img_copy:
            img_copy.save(path_png, format="PNG")
            # Output teks sesuai permintaan
            print("Format gambar berhasil diubah menjadi PNG dan disimpan dengan nama image_converted.png")

    except Exception as e:
        print(f"Terjadi kesalahan: {e}")

if __name__ == "__main__":
    main()