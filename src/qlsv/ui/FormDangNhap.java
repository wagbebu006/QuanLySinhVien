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
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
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
import qlsv.util.UITheme;
import qlsv.util.Validator;

/**
 * Màn hình Đăng nhập hệ thống Quản lý Sinh viên và Điểm.
 * Đã tích hợp logo Trường Đại học Công nghệ Giao thông Vận tải (UTT)
 * và bộ màu nhận diện Navy - Cam đồng bộ với các màn hình còn lại.
 */
public class FormDangNhap extends JFrame {

    private static final long serialVersionUID = 1L;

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
     * Dựng các thành phần giao diện Swing gồm banner logo UTT bên trái và form đăng nhập bên phải.
     */
    private void khoiTaoGiaoDien() {
        setTitle("Đăng nhập - Quản lý Sinh viên & Điểm | UTT");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 400);
        setResizable(false);
        setLocationRelativeTo(null);
        UITheme.applyWindowIcon(this);

        JPanel pnlRoot = new JPanel(new BorderLayout());
        pnlRoot.setBackground(Color.WHITE);

        // ================= BÊN TRÁI: BANNER LOGO UTT =================
        JPanel pnlBrand = new JPanel();
        pnlBrand.setPreferredSize(new Dimension(265, 380));
        pnlBrand.setBackground(UITheme.NAVY_PRIMARY);
        pnlBrand.setLayout(new BoxLayout(pnlBrand, BoxLayout.Y_AXIS));
        pnlBrand.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 4, UITheme.ORANGE_ACCENT),
                BorderFactory.createEmptyBorder(38, 20, 30, 20)
        ));

        JLabel lblLogo = new JLabel();
        lblLogo.setAlignmentX(CENTER_ALIGNMENT);
        ImageIcon logoFull = UITheme.loadIcon(UITheme.LOGO_FULL_PATH, 190, 180);
        if (logoFull != null) {
            lblLogo.setIcon(logoFull);
        } else {
            lblLogo.setText("UTT");
            lblLogo.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 34));
            lblLogo.setForeground(UITheme.ORANGE_ACCENT);
        }

        JLabel lblBrandTitle = new JLabel("QUẢN LÝ SINH VIÊN");
        lblBrandTitle.setAlignmentX(CENTER_ALIGNMENT);
        lblBrandTitle.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 15));
        lblBrandTitle.setForeground(Color.WHITE);

        JLabel lblBrandSub = new JLabel("VÀ ĐIỂM HỌC PHẦN");
        lblBrandSub.setAlignmentX(CENTER_ALIGNMENT);
        lblBrandSub.setFont(new Font(UITheme.FONT_FAMILY, Font.PLAIN, 12));
        lblBrandSub.setForeground(UITheme.ORANGE_SOFT);

        JLabel lblBrandFoot = new JLabel("Java Swing • MySQL JDBC");
        lblBrandFoot.setAlignmentX(CENTER_ALIGNMENT);
        lblBrandFoot.setFont(new Font(UITheme.FONT_FAMILY, Font.ITALIC, 11));
        lblBrandFoot.setForeground(new Color(180, 188, 222));

        pnlBrand.add(Box.createVerticalGlue());
        pnlBrand.add(lblLogo);
        pnlBrand.add(Box.createVerticalStrut(20));
        pnlBrand.add(lblBrandTitle);
        pnlBrand.add(Box.createVerticalStrut(4));
        pnlBrand.add(lblBrandSub);
        pnlBrand.add(Box.createVerticalGlue());
        pnlBrand.add(lblBrandFoot);

        pnlRoot.add(pnlBrand, BorderLayout.WEST);

        // ================= BÊN PHẢI: FORM ĐĂNG NHẬP =================
        JPanel pnlRight = new JPanel(new BorderLayout(0, 10));
        pnlRight.setBackground(Color.WHITE);
        pnlRight.setBorder(BorderFactory.createEmptyBorder(34, 34, 28, 34));

        // Tiêu đề (dùng BorderLayout để chữ không bao giờ bị cắt trên Windows L&F)
        JPanel pnlHeader = new JPanel(new BorderLayout(0, 6));
        pnlHeader.setOpaque(false);

        JPanel pnlHeaderText = new JPanel(new java.awt.GridLayout(2, 1, 0, 3));
        pnlHeaderText.setOpaque(false);

        JLabel lblTieuDe = new JLabel("ĐĂNG NHẬP HỆ THỐNG");
        lblTieuDe.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 21));
        lblTieuDe.setForeground(UITheme.NAVY_PRIMARY);

        JLabel lblMoTa = new JLabel("Vui lòng nhập tài khoản để tiếp tục");
        lblMoTa.setFont(new Font(UITheme.FONT_FAMILY, Font.PLAIN, 13));
        lblMoTa.setForeground(UITheme.TEXT_MUTED);

        pnlHeaderText.add(lblTieuDe);
        pnlHeaderText.add(lblMoTa);

        JPanel pnlLineWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
        pnlLineWrap.setOpaque(false);
        JLabel lblUnderline = new JLabel();
        lblUnderline.setOpaque(true);
        lblUnderline.setBackground(UITheme.ORANGE_ACCENT);
        lblUnderline.setPreferredSize(new Dimension(64, 3));
        pnlLineWrap.add(lblUnderline);

        pnlHeader.add(pnlHeaderText, BorderLayout.CENTER);
        pnlHeader.add(pnlLineWrap, BorderLayout.SOUTH);

        pnlRight.add(pnlHeader, BorderLayout.NORTH);

        // Các ô nhập liệu
        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel lblTenDangNhap = new JLabel("Tên đăng nhập");
        lblTenDangNhap.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 13));
        lblTenDangNhap.setForeground(UITheme.TEXT_DARK);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(6, 0, 4, 0);
        pnlForm.add(lblTenDangNhap, gbc);

        txtTenDangNhap = new JTextField();
        txtTenDangNhap.setFont(new Font(UITheme.FONT_FAMILY, Font.PLAIN, 14));
        txtTenDangNhap.setBorder(UITheme.createInputBorder());
        txtTenDangNhap.setPreferredSize(new Dimension(260, 36));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 12, 0);
        pnlForm.add(txtTenDangNhap, gbc);

        JLabel lblMatKhau = new JLabel("Mật khẩu");
        lblMatKhau.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 13));
        lblMatKhau.setForeground(UITheme.TEXT_DARK);
        gbc.gridy = 2;
        gbc.insets = new Insets(2, 0, 4, 0);
        pnlForm.add(lblMatKhau, gbc);

        txtMatKhau = new JPasswordField();
        txtMatKhau.setFont(new Font(UITheme.FONT_FAMILY, Font.PLAIN, 14));
        txtMatKhau.setBorder(UITheme.createInputBorder());
        txtMatKhau.setPreferredSize(new Dimension(260, 36));
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlForm.add(txtMatKhau, gbc);

        JLabel lblGoiY = new JLabel("Tài khoản mẫu: admin / 123456  hoặc  gv01 / 123456");
        lblGoiY.setFont(new Font(UITheme.FONT_FAMILY, Font.ITALIC, 11));
        lblGoiY.setForeground(UITheme.TEXT_MUTED);
        lblGoiY.setHorizontalAlignment(SwingConstants.LEFT);
        gbc.gridy = 4;
        gbc.insets = new Insets(4, 0, 0, 0);
        pnlForm.add(lblGoiY, gbc);

        pnlRight.add(pnlForm, BorderLayout.CENTER);

        // Nút bấm
        JPanel pnlNut = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        pnlNut.setBackground(Color.WHITE);

        btnThoat = new JButton("Thoát");
        btnThoat.setPreferredSize(new Dimension(96, 36));
        UITheme.styleButton(btnThoat, UITheme.NEUTRAL, UITheme.NEUTRAL_HOVER, Color.WHITE);

        btnDangNhap = new JButton("Đăng nhập");
        btnDangNhap.setPreferredSize(new Dimension(132, 36));
        UITheme.styleButton(btnDangNhap, UITheme.NAVY_PRIMARY, UITheme.NAVY_LIGHT, Color.WHITE);

        pnlNut.add(btnThoat);
        pnlNut.add(btnDangNhap);
        pnlRight.add(pnlNut, BorderLayout.SOUTH);

        pnlRoot.add(pnlRight, BorderLayout.CENTER);
        setContentPane(pnlRoot);

        // Cho phép nhấn Enter để kích hoạt nút Đăng nhập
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
     * Xử lý logic đăng nhập: kiểm tra rỗng bằng Validator -> gọi DAO -> mở FormTrangChu.
     */
    private void xuLyDangNhap() {
        String tenDangNhap = txtTenDangNhap.getText().trim();
        String matKhau = new String(txtMatKhau.getPassword()).trim();

        if (Validator.laChuoiRong(tenDangNhap)) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập tên đăng nhập!",
                    "Thiếu thông tin",
                    JOptionPane.WARNING_MESSAGE);
            txtTenDangNhap.requestFocus();
            return;
        }

        if (Validator.laChuoiRong(matKhau)) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập mật khẩu!",
                    "Thiếu thông tin",
                    JOptionPane.WARNING_MESSAGE);
            txtMatKhau.requestFocus();
            return;
        }

        TaiKhoan taiKhoan = taiKhoanDAO.kiemTraDangNhap(tenDangNhap, matKhau);

        if (taiKhoan != null) {
            JOptionPane.showMessageDialog(this,
                    "Đăng nhập thành công!\nXin chào: " + taiKhoan.getHoTen()
                    + " (" + taiKhoan.getVaiTro() + ")",
                    "Thành công",
                    JOptionPane.INFORMATION_MESSAGE);

            FormTrangChu formTrangChu = new FormTrangChu(taiKhoan);
            formTrangChu.setVisible(true);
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
