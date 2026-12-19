# DocumentationPractice (Modul 3 - Codelab 2)

Proyek latihan penulisan dokumentasi kode sumber menggunakan **JavaDoc**, komentar inline, dan panduan proyek melalui **README.md**.

## Fitur Utama

- Demonstrasi komentar inline yang jelas pada `DocumentationExample.java`
- Dokumentasi JavaDoc lengkap (`@param`, `@return`, `@throws`, `@author`, `@version`) pada `Calculator.java`
- Operasi kalkulator dasar: penjumlahan, pengurangan, perkalian, dan pembagian dengan validasi pembagi nol

## Struktur Proyek

```text
Codelab-2-DocumentationPractice/
├── README.md
└── src/
    ├── Calculator.java
    └── DocumentationExample.java
```

## Instalasi & Cara Menjalankan

1. Clone repositori:
   ```bash
   git clone https://github.com/FarrelAnshari/Pemrograman_Lanjut-.git
   ```
2. Masuk ke direktori proyek:
   ```bash
   cd PL-3-Environment-Documentation/Codelab-2-DocumentationPractice
   ```
3. Kompilasi dan jalankan program:
   ```bash
   javac src/*.java
   java -cp src DocumentationExample
   ```
4. Generate dokumentasi HTML JavaDoc (opsional):
   ```bash
   javadoc -d docs src/*.java
   ```
