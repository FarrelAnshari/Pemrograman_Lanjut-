package org.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

public class InputMahasiswa {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> daftarNama = new ArrayList<>();
        List<Integer> daftarSemester = new ArrayList<>();
        List<String> daftarMatkul = new ArrayList<>();

        System.out.println("Masukkan data mahasiswa. Ketik 'selesai' pada nama untuk mengakhiri");

        while (true) {
            System.out.print("Masukkan Nama: ");
            String nama = scanner.nextLine().trim();

            if (nama.equalsIgnoreCase("selesai")) {
                break;
            }

            if (daftarNama.contains(nama)) {
                System.out.println("Nama sudah ada, masukkan nama yang berbeda!\n");
                continue;
            }

            System.out.print("Masukkan Semester: ");
            int semester = Integer.parseInt(scanner.nextLine());

            System.out.print("Masukkan Mata Kuliah: ");
            String matkul = scanner.nextLine();

            daftarNama.add(nama);
            daftarSemester.add(semester);
            daftarMatkul.add(matkul);

            System.out.println("Data berhasil disimpan!\n");
        }

        simpanKeExcel(daftarNama, daftarSemester, daftarMatkul);
        System.out.println("Data berhasil disimpan ke file data_mahasiswa.xlsx !");
    }

    private static void simpanKeExcel(List<String> nama, List<Integer> semester, List<String> matkul) {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Mahasiswa");

        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Nama");
        header.createCell(1).setCellValue("Semester");
        header.createCell(2).setCellValue("Mata Kuliah");

        for (int i = 0; i < nama.size(); i++) {
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(nama.get(i));
            row.createCell(1).setCellValue(semester.get(i));
            row.createCell(2).setCellValue(matkul.get(i));
        }

        try {
            FileOutputStream output = new FileOutputStream("src/main/resources/data_mahasiswa.xlsx");
            workbook.write(output);
            output.close();
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}