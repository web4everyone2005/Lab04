package com.example.lab3.view;

import com.example.lab3.controller.DTCController;
import javax.swing.*;
import java.awt.*;

public class DTCView extends JFrame {

    // Khai báo các thành phần GUI cần truy cập
    private final JTextField dayField;
    private final JTextField monthField;
    private final JTextField yearField;
    private final DTCController controller;

    public DTCView() {
        // Khởi tạo Controller
        controller = new DTCController();

        // 1. Cấu hình Cửa Sổ (Form1)
        setTitle("Form1 - Date Time Checker");
        setSize(400, 350);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE); // Quan trọng cho Figure 2
        setLayout(new BorderLayout());
        setResizable(false);
        setLocationRelativeTo(null); // Đặt giữa màn hình

        // 2. Panel Header (Tương tự Hình 1)
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Placeholder cho Logo FPT University
        JLabel logoLabel = new JLabel("FPT UNIVERSITY", SwingConstants.CENTER);
        logoLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerPanel.add(logoLabel);

        // Tiêu đề "Date Time Checker"
        JLabel titleLabel = new JLabel("Date Time Checker", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 123, 255));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT); // Căn giữa tiêu đề
        headerPanel.add(titleLabel);

        add(headerPanel, BorderLayout.NORTH);

        // 3. Panel Form Nhập liệu (Day, Month, Year)
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        dayField = new JTextField(5);
        monthField = new JTextField(5);
        yearField = new JTextField(5);

        formPanel.add(new JLabel("Day"));
        formPanel.add(dayField);
        formPanel.add(new JLabel("Month"));
        formPanel.add(monthField);
        formPanel.add(new JLabel("Year"));
        formPanel.add(yearField);

        add(formPanel, BorderLayout.CENTER);

        // 4. Panel Buttons (Clear, Check)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton clearButton = new JButton("Clear");
        JButton checkButton = new JButton("Check");

        // Gán sự kiện
        clearButton.addActionListener(e -> clearFields());
        checkButton.addActionListener(e -> performCheck());

        buttonPanel.add(clearButton);
        buttonPanel.add(checkButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // 5. Xử lý sự kiện Đóng Cửa Sổ (Figure 2: Confirm Message Box)
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                showConfirmExitDialog();
            }
        });

        setVisible(true);
    }

    // --- Các phương thức xử lý sự kiện ---

    private void clearFields() {
        dayField.setText("");
        monthField.setText("");
        yearField.setText("");
    }

    private void performCheck() {
        String day = dayField.getText();
        String month = monthField.getText();
        String year = yearField.getText();

        String result = controller.checkDate(day, month, year);

        if (result.startsWith("Error:")) {
            // FIGURE 5 & 6: Hiển thị hộp thoại Error
            String errorMessage = result.substring(6).trim();
            JOptionPane.showMessageDialog(this, errorMessage, "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            // FIGURE 7: Hiển thị hộp thoại Message (Valid/Invalid Date)
            JOptionPane.showMessageDialog(this, result, "Message", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void showConfirmExitDialog() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure to exit?", // Figure 2
                "Confirm",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE
        );
        if (confirm == JOptionPane.YES_OPTION) {
            dispose(); // Đóng cửa sổ và giải phóng tài nguyên
        }
    }
}