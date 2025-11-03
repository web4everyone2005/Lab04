package com.example.lab3;

import com.example.lab3.view.DTCView;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // SwingUtilities.invokeLater đảm bảo GUI chạy đúng trên luồng riêng
        SwingUtilities.invokeLater(() -> {
            new DTCView();
        });
    }
}