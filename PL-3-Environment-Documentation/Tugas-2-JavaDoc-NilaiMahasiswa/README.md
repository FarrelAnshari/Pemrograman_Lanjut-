# Tugas 2 - Dokumentasi JavaDoc & README (Nilai Mahasiswa)

Program hasil refactoring dari **Modul 2 Tugas 3** yang dilengkapi dengan dokumentasi **JavaDoc** lengkap pada setiap kelas, konstruktor, dan method, serta panduan proyek pada `README.md`.

## Fitur Utama

- Input interaktif nama serta nilai Tugas, UTS, dan UAS dengan validasi rentang `0 - 100`
- Perhitungan nilai akhir berbobot (`30% Tugas + 30% UTS + 40% UAS`)
- Konversi otomatis nilai akhir menjadi grade huruf (`A` - `E`)
- Dokumentasi JavaDoc lengkap (`@author`, `@version`, `@param`, `@return`)

## Instalasi & Cara Menjalankan

```bash
javac src/NilaiMahasiswaSesudah.java
java -cp src NilaiMahasiswaSesudah
```

## Generate JavaDoc HTML

```bash
javadoc -d docs -author -version src/NilaiMahasiswaSesudah.java
```
