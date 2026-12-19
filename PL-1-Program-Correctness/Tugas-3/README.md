# Modul 1 - Tugas 3: Program Penentuan Kelulusan Mahasiswa

## 1. Spesifikasi Formal

`{| nama != null && !nama.isBlank() && 0 <= nilai <= 100 |}`  
`C` (menentukan status kelulusan: `"Lulus"` jika `nilai >= 60`, `"Tidak Lulus"` jika `nilai < 60`)  
`{| (nilai >= 60 -> status == "Lulus") && (nilai < 60 -> status == "Tidak Lulus") |}`

- **Precondition (P)**: Nama mahasiswa tidak kosong dan nilai ujian akhir berada pada rentang valid `0 <= nilai <= 100`.
- **Command (C)**: Program membandingkan nilai ujian akhir dengan batas kelulusan `60`.
- **Postcondition (Q)**: Program menampilkan nama mahasiswa beserta status `"Lulus"` atau `"Tidak Lulus"` secara deterministik sesuai ketentuan.

## 2. Spesifikasi Informal

- **Parameter / Input**:
  - `nama` (`String`): Nama lengkap mahasiswa.
  - `nilai` (`int`): Nilai ujian akhir mahasiswa (0 s.d. 100).
- **Returns / Output**:
  - Menampilkan nama mahasiswa dan status kelulusannya (`Lulus` jika nilai >= 60, `Tidak Lulus` jika nilai < 60).
