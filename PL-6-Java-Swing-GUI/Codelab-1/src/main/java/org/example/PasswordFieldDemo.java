package org.example;
import javax.swing.*;
import java.awt.*;

public class PasswordFieldDemo {
    public static void main(String[] args)
    {
        // Frame utama
        JFrame frame = new JFrame("Password Validation");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        // Label
        JLabel label = new JLabel("Enter PIN (6 digits only): ");
        frame.add(label);

        // Password Field
        JPasswordField passwordField = new JPasswordField(10);
        frame.add(passwordField);

        // Tombol Check
        JButton button = new JButton("Validate");
        frame.add(button);

        // Validasi PIN
        button.addActionListener(e -> {
            String password = new String(passwordField.getPassword());

            if (password.length() != 6) {
                JOptionPane.showMessageDialog(
                        frame, "PIN harus terdiri dari 6 karakter!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE

                );
                return;
            }
            if (!password.matches("\\d+")){
                JOptionPane.showMessageDialog(
                        frame,
                        "PIN Salah(Digit Only)!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            JOptionPane.showMessageDialog(
                    frame,
                    "PIN Benar!",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE
            );

        });

        // Tampilkan frame
        frame.setVisible(true);
    }
}
