package qlsv.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import qlsv.dao.TaiKhoanDAO;
import qlsv.model.TaiKhoan;

/**
 * Màn hình Đăng nhập hệ thống Quản lý Sinh viên và Điểm.
 * Chức năng: Kiểm tra dữ liệu nhập, xác thực với MySQL qua TaiKhoanDAO,
 * và truyền đối tượng TaiKhoan sang FormTrangChu để phân quyền.
 */
public class FormDangNhap extends JFrame {

    private JTextField txtTenDangNhap;
    private JPasswordField txtMatKhau;
    private JButton btnDangNhap;
    private JButton btnThoat;

    private final TaiKhoanDAO taiKhoanDAO;

    public FormDangNhap() {
        this.taiKhoanDAO = new TaiKhoanDAO();
        khoiTaoGiaoDien();
        ganSuKien();
    }

    /**
     * Dựng các thành phần giao diện Swing.
     */
    private void khoiTaoGiaoDien() {
        setTitle("Đăng nhập - Quản lý Sinh viên & Điểm");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(430, 270);
        setResizable(false);
        setLocationRelativeTo(null); // Căn giữa màn hình

        JPanel pnlChinh = new JPanel(new BorderLayout(10, 10));
        pnlChinh.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));
        pnlChinh.setBackground(Color.WHITE);

        // --- Phần tiêu đề phía trên ---
        JLabel lblTieuDe = new JLabel("ĐĂNG NHẬP HỆ THỐNG", SwingConstants.CENTER);
        lblTieuDe.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTieuDe.setForeground(new Color(25, 118, 210));
        pnlChinh.add(lblTieuDe, BorderLayout.NORTH);

        // --- Phần form nhập liệu ở giữa ---
        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 6, 8, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Dòng 1: Tên đăng nhập
        JLabel lblTenDangNhap = new JLabel("Tên đăng nhập:");
        lblTenDangNhap.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.35;
        pnlForm.add(lblTenDangNhap, gbc);

        txtTenDangNhap = new JTextField(18);
        txtTenDangNhap.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.65;
        pnlForm.add(txtTenDangNhap, gbc);

        // Dòng 2: Mật khẩu
        JLabel lblMatKhau = new JLabel("Mật khẩu:");
        lblMatKhau.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.35;
        pnlForm.add(lblMatKhau, gbc);

        txtMatKhau = new JPasswordField(18);
        txtMatKhau.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.65;
        pnlForm.add(txtMatKhau, gbc);

        pnlChinh.add(pnlForm, BorderLayout.CENTER);

        // --- Phần nút bấm phía dưới ---
        JPanel pnlNut = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        pnlNut.setBackground(Color.WHITE);

        btnDangNhap = new JButton("Đăng nhập");
        btnDangNhap.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnDangNhap.setPreferredSize(new Dimension(120, 34));
        btnDangNhap.setBackground(new Color(25, 118, 210));
        btnDangNhap.setForeground(Color.WHITE);
        btnDangNhap.setFocusPainted(false);

        btnThoat = new JButton("Thoát");
        btnThoat.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnThoat.setPreferredSize(new Dimension(100, 34));
        btnThoat.setFocusPainted(false);

        pnlNut.add(btnDangNhap);
        pnlNut.add(btnThoat);
        pnlChinh.add(pnlNut, BorderLayout.SOUTH);

        setContentPane(pnlChinh);

        // Cho phép nhấn phím Enter để kích hoạt nút Đăng nhập
        getRootPane().setDefaultButton(btnDangNhap);
    }

    /**
     * Gắn sự kiện click cho các nút.
     */
    private void ganSuKien() {
        btnDangNhap.addActionListener(e -> xuLyDangNhap());
        btnThoat.addActionListener(e -> xuLyThoat());
    }

    /**
     * Xử lý logic đăng nhập: kiểm tra rỗng -> gọi DAO -> mở FormTrangChu.
     */
    private void xuLyDangNhap() {
        String tenDangNhap = txtTenDangNhap.getText().trim();
        // JPasswordField trả về char[] thay vì String để tăng tính bảo mật
        String matKhau = new String(txtMatKhau.getPassword()).trim();

        // 1. Kiểm tra dữ liệu rỗng
        if (tenDangNhap.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập tên đăng nhập!",
                    "Thiếu thông tin",
                    JOptionPane.WARNING_MESSAGE);
            txtTenDangNhap.requestFocus();
            return;
        }

        if (matKhau.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập mật khẩu!",
                    "Thiếu thông tin",
                    JOptionPane.WARNING_MESSAGE);
            txtMatKhau.requestFocus();
            return;
        }

        // 2. Gọi tầng DAO để kiểm tra tài khoản trong MySQL
        TaiKhoan taiKhoan = taiKhoanDAO.kiemTraDangNhap(tenDangNhap, matKhau);

        if (taiKhoan != null) {
            JOptionPane.showMessageDialog(this,
                    "Đăng nhập thành công!\nXin chào: " + taiKhoan.getHoTen()
                    + " (" + taiKhoan.getVaiTro() + ")",
                    "Thành công",
                    JOptionPane.INFORMATION_MESSAGE);

            // 3. Mở FormTrangChu và truyền đối tượng TaiKhoan sang để hiển thị & phân quyền
            FormTrangChu formTrangChu = new FormTrangChu(taiKhoan);
            formTrangChu.setVisible(true);

            // Đóng màn hình đăng nhập hiện tại
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Tên đăng nhập hoặc mật khẩu không chính xác!\n(Hoặc chưa kết nối được tới MySQL)",
                    "Đăng nhập thất bại",
                    JOptionPane.ERROR_MESSAGE);
            txtMatKhau.setText("");
            txtMatKhau.requestFocus();
        }
    }

    /**
     * Xử lý thoát chương trình có hộp thoại xác nhận.
     */
    private void xuLyThoat() {
        int luaChon = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn thoát chương trình?",
                "Xác nhận thoát",
                JOptionPane.YES_NO_OPTION);
        if (luaChon == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
