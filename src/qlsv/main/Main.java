package qlsv.main;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import qlsv.ui.FormDangNhap;

/**
 * Điểm khởi chạy chính (Entry Point) của chương trình Quản lý Sinh viên và Điểm.
 */
public class Main {

    public static void main(String[] args) {
        // Thiết lập giao diện hiện đại hơn (Nimbus hoặc giao diện hệ điều hành Windows)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Nếu không áp dụng được thì giữ nguyên giao diện mặc định của Swing
        }

        // Khởi chạy Swing trên luồng Event Dispatch Thread (EDT) theo đúng chuẩn Java Swing
        SwingUtilities.invokeLater(() -> {
            FormDangNhap formDangNhap = new FormDangNhap();
            formDangNhap.setVisible(true);
        });
    }
}
