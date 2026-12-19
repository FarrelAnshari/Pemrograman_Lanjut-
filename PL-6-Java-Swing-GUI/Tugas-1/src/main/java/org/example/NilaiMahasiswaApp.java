package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class NilaiMahasiswaApp extends JFrame {
    private JTextField tfNim, tfNama, tfTugas, tfUts, tfUas;
    private JTable table;
    private DefaultTableModel model;
    private int selectedRow = -1;
    private final String FILE_NAME = "data_nilai_mahasiswa.csv";

    public NilaiMahasiswaApp() {
        setTitle("Sistem Penghitung Nilai Mahasiswa");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.add("Form Input", createFormPanel());
        tabbedPane.add("Data Nilai", createTablePanel());

        add(tabbedPane);
        loadDataFromFile();
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel header = new JLabel("Form Input Nilai Mahasiswa", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 20));
        panel.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));
        form.setBorder(new EmptyBorder(0, 120, 0, 120));

        tfNim = new JTextField();
        tfNama = new JTextField();
        tfTugas = new JTextField();
        tfUts = new JTextField();
        tfUas = new JTextField();

        JLabel lblNim = new JLabel("NIM");
        lblNim.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel lblNama = new JLabel("Nama");
        lblNama.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel lblTugas = new JLabel("Nilai Tugas");
        lblTugas.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel lblUts = new JLabel("Nilai UTS");
        lblUts.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel lblUas = new JLabel("Nilai UAS");
        lblUas.setHorizontalAlignment(SwingConstants.RIGHT);

        form.add(lblNim);
        form.add(tfNim);
        form.add(lblNama);
        form.add(tfNama);
        form.add(lblTugas);
        form.add(tfTugas);
        form.add(lblUts);
        form.add(tfUts);
        form.add(lblUas);
        form.add(tfUas);

        panel.add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JButton btnTambah = createButton("Tambah");
        JButton btnUpdate = createButton("Update");
        JButton btnHapus = createButton("Hapus");
        JButton btnReset = createButton("Reset");

        btnTambah.addActionListener(e -> tambahData());
        btnUpdate.addActionListener(e -> updateData());
        btnHapus.addActionListener(e -> hapusData());
        btnReset.addActionListener(e -> resetForm());

        buttons.add(btnTambah);
        buttons.add(btnUpdate);
        buttons.add(btnHapus);
        buttons.add(btnReset);

        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        model = new DefaultTableModel(new String[]{
                "NIM", "Nama", "Tugas", "UTS", "UAS", "Nilai Akhir", "Grade"
        }, 0);

        table = new JTable(model);
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(30, 144, 255));
        table.getTableHeader().setForeground(Color.WHITE);

        table.getSelectionModel().addListSelectionListener(e -> {
            selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) loadSelectedData();
        });

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(new Color(30, 144, 255));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        return button;
    }

    private void tambahData() {
        if (!validInput()) return;

        double tugas = Double.parseDouble(tfTugas.getText());
        double uts = Double.parseDouble(tfUts.getText());
        double uas = Double.parseDouble(tfUas.getText());

        double nilaiAkhir = (tugas * 0.3) + (uts * 0.3) + (uas * 0.4);
        String grade = hitungGrade(nilaiAkhir);

        model.addRow(new Object[]{
                tfNim.getText(), tfNama.getText(), tugas, uts, uas, nilaiAkhir, grade
        });
        saveDataToFile();

        JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan");

        resetForm();
    }

    private void updateData() {
        if (selectedRow < 0 || !validInput()) return;

        double tugas = Double.parseDouble(tfTugas.getText());
        double uts = Double.parseDouble(tfUts.getText());
        double uas = Double.parseDouble(tfUas.getText());

        double nilaiAkhir = (tugas * 0.3) + (uts * 0.3) + (uas * 0.4);
        String grade = hitungGrade(nilaiAkhir);

        model.setValueAt(tfNim.getText(), selectedRow, 0);
        model.setValueAt(tfNama.getText(), selectedRow, 1);
        model.setValueAt(tugas, selectedRow, 2);
        model.setValueAt(uts, selectedRow, 3);
        model.setValueAt(uas, selectedRow, 4);
        model.setValueAt(nilaiAkhir, selectedRow, 5);
        model.setValueAt(grade, selectedRow, 6);

        saveDataToFile();

        JOptionPane.showMessageDialog(this, "Data berhasil diupdate");
    }

    private void hapusData() {
        if (selectedRow >= 0) {
            model.removeRow(selectedRow);
            saveDataToFile();

            JOptionPane.showMessageDialog(this, "Data berhasil dihapus");

            resetForm();
        }
    }

    private void loadSelectedData() {
        tfNim.setText(model.getValueAt(selectedRow, 0).toString());
        tfNama.setText(model.getValueAt(selectedRow, 1).toString());
        tfTugas.setText(model.getValueAt(selectedRow, 2).toString());
        tfUts.setText(model.getValueAt(selectedRow, 3).toString());
        tfUas.setText(model.getValueAt(selectedRow, 4).toString());
    }

    private void resetForm() {
        tfNim.setText("");
        tfNama.setText("");
        tfTugas.setText("");
        tfUts.setText("");
        tfUas.setText("");
        table.clearSelection();
        selectedRow = -1;
    }

    private boolean validInput() {
        if (tfNim.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "NIM belum terisi");
            return false;
        }
        if (!tfNim.getText().matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "NIM harus berupa angka");
            return false;
        }
        if (tfNama.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama belum terisi");
            return false;
        }
        if (!tfNama.getText().matches("[a-zA-Z\\s]+")) {
            JOptionPane.showMessageDialog(this, "Nama harus berupa huruf");
            return false;
        }
        if (tfTugas.getText().isEmpty() || tfUts.getText().isEmpty() || tfUas.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nilai belum lengkap");
            return false;
        }
        if (!tfTugas.getText().matches("\\d+(\\.\\d+)?") ||
                !tfUts.getText().matches("\\d+(\\.\\d+)?") ||
                !tfUas.getText().matches("\\d+(\\.\\d+)?")) {
            JOptionPane.showMessageDialog(this, "Nilai harus berupa angka");
            return false;
        }
        return true;
    }

    private String hitungGrade(double nilai) {
        if (nilai >= 85) return "A";
        if (nilai >= 75) return "B";
        if (nilai >= 65) return "C";
        if (nilai >= 50) return "D";
        return "E";
    }

    private void saveDataToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                for (int j = 0; j < model.getColumnCount(); j++) {
                    bw.write(model.getValueAt(i, j).toString());
                    if (j < model.getColumnCount() - 1) bw.write(",");
                }
                bw.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data");
        }
    }

    private void loadDataFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                model.addRow(line.split(","));
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NilaiMahasiswaApp().setVisible(true));
    }
}
