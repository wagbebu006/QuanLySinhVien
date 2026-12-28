package qlsv.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import qlsv.model.TaiKhoan;
import qlsv.util.UITheme;

/**
 * Màn hình Trang chủ (Main Dashboard) của hệ thống Quản lý Sinh viên và Điểm.
 * Đã tích hợp logo Trường ĐH Công nghệ GTVT (UTT) và ghép hoàn chỉnh
 * module `PanelQuanLySinhVien` (phần của Hưng).
 */
public class FormTrangChu extends JFrame {

    private static final long serialVersionUID = 1L;

    private final TaiKhoan taiKhoanDangNhap;
    private JTabbedPane tabbedPane;
    private JLabel lblThongTinNguoiDung;
    private JButton btnDangXuat;

    public FormTrangChu(TaiKhoan taiKhoanDangNhap) {
        this.taiKhoanDangNhap = taiKhoanDangNhap;
        khoiTaoGiaoDien();
        phanQuyenGiaoDien();
        ganSuKien();
    }

    /**
     * Dựng khung giao diện chính gồm thanh Header UTT phía trên và JTabbedPane ở giữa.
     */
    private void khoiTaoGiaoDien() {
        setTitle("Hệ thống Quản lý Sinh viên và Điểm - UTT");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 720);
        setMinimumSize(new Dimension(920, 620));
        setLocationRelativeTo(null);
        UITheme.applyWindowIcon(this);

        JPanel pnlChinh = new JPanel(new BorderLayout());
        pnlChinh.setBackground(UITheme.BG_APP);

        // ================= THANH TIÊU ĐỀ (HEADER) =================
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(UITheme.NAVY_PRIMARY);
        pnlHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, UITheme.ORANGE_ACCENT),
                BorderFactory.createEmptyBorder(8, 16, 8, 20)
        ));

        JPanel pnlBrand = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        pnlBrand.setOpaque(false);

        JLabel lblLogo = new JLabel();
        ImageIcon logo = UITheme.loadIcon(UITheme.LOGO_EMBLEM_PATH, 42, 42);
        if (logo != null) {
            lblLogo.setIcon(logo);
        } else {
            lblLogo.setText("UTT");
            lblLogo.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 16));
            lblLogo.setForeground(UITheme.ORANGE_ACCENT);
        }

        JPanel pnlBrandText = new JPanel(new java.awt.GridLayout(2, 1, 0, 1));
        pnlBrandText.setOpaque(false);
        pnlBrandText.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 16));

        JLabel lblTenHeThong = new JLabel("HỆ THỐNG QUẢN LÝ SINH VIÊN & ĐIỂM");
        lblTenHeThong.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 17));
        lblTenHeThong.setForeground(Color.WHITE);

        JLabel lblTruong = new JLabel("University of Transport Technology (UTT)");
        lblTruong.setFont(new Font(UITheme.FONT_FAMILY, Font.PLAIN, 12));
        lblTruong.setForeground(UITheme.ORANGE_SOFT);

        pnlBrandText.add(lblTenHeThong);
        pnlBrandText.add(lblTruong);

        pnlBrand.add(lblLogo);
        pnlBrand.add(pnlBrandText);
        pnlHeader.add(pnlBrand, BorderLayout.WEST);

        // Khu vực thông tin user + nút Đăng xuất ở góc phải
        JPanel pnlNguoiDung = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 4));
        pnlNguoiDung.setOpaque(false);

        String tenHienThi = (taiKhoanDangNhap != null) ? taiKhoanDangNhap.getHoTen() : "Khách";
        String vaiTroHienThi = (taiKhoanDangNhap != null) ? taiKhoanDangNhap.getVaiTro() : "N/A";

        lblThongTinNguoiDung = new JLabel("Xin chào: " + tenHienThi + "  |  Vai trò: " + vaiTroHienThi);
        lblThongTinNguoiDung.setFont(new Font(UITheme.FONT_FAMILY, Font.PLAIN, 13));
        lblThongTinNguoiDung.setForeground(Color.WHITE);
        lblThongTinNguoiDung.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 6));

        btnDangXuat = new JButton("Đăng xuất");
        btnDangXuat.setPreferredSize(new Dimension(108, 32));
        UITheme.styleButton(btnDangXuat, UITheme.ORANGE_ACCENT, UITheme.ORANGE_HOVER, Color.WHITE);

        pnlNguoiDung.add(lblThongTinNguoiDung);
        pnlNguoiDung.add(btnDangXuat);
        pnlHeader.add(pnlNguoiDung, BorderLayout.EAST);

        pnlChinh.add(pnlHeader, BorderLayout.NORTH);

        // ================= KHU VỰC CÁC TAB CHỨC NĂNG =================
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 13));
        tabbedPane.setBackground(UITheme.BG_APP);
        pnlChinh.add(tabbedPane, BorderLayout.CENTER);

        setContentPane(pnlChinh);
    }

    /**
     * Thêm các tab chức năng dựa trên vai trò của tài khoản đang đăng nhập.
     * - ADMIN: toàn quyền truy cập đủ 4 tab (Sinh viên, Môn học, Điểm, Thống kê).
     * - GIANGVIEN: chỉ thấy tab Quản lý Điểm và Thống kê & Báo cáo.
     */
    private void phanQuyenGiaoDien() {
        boolean laAdmin = (taiKhoanDangNhap != null && taiKhoanDangNhap.laAdmin());

        // --- TAB 1: QUẢN LÝ SINH VIÊN (Chỉ ADMIN được thấy) - ĐÃ GHÉP CODE HƯNG ---
        if (laAdmin) {
            JPanel pnlSinhVien = new PanelQuanLySinhVien();
            tabbedPane.addTab("Quản lý Sinh viên", pnlSinhVien);
        }

        // --- TAB 2: QUẢN LÝ MÔN HỌC (Chỉ ADMIN được thấy) ---
        if (laAdmin) {
            // TODO [GHÉP CODE LONG]: Khi Long xong nhánh `long-monhoc`, thay dòng dưới bằng:
            // JPanel pnlMonHoc = new PanelQuanLyMonHoc();
            JPanel pnlMonHoc = taoPanelTam(
                    "QUẢN LÝ MÔN HỌC",
                    "Phụ trách: Long (nhánh long-monhoc)",
                    "Thay bằng: new PanelQuanLyMonHoc()"
            );
            tabbedPane.addTab("Quản lý Môn học", pnlMonHoc);
        }

        // --- TAB 3: QUẢN LÝ ĐIỂM (ADMIN và GIANGVIEN đều được dùng) ---
        // TODO [GHÉP CODE QUỲNH]: Khi Quỳnh xong nhánh `quynh-diem`, thay dòng dưới bằng:
        // JPanel pnlDiem = new PanelQuanLyDiem();
        JPanel pnlDiem = taoPanelTam(
                "QUẢN LÝ ĐIỂM",
                "Phụ trách: Quỳnh (nhánh quynh-diem)",
                "Thay bằng: new PanelQuanLyDiem()"
        );
        tabbedPane.addTab("Quản lý Điểm", pnlDiem);

        // --- TAB 4: THỐNG KÊ & BÁO CÁO (ADMIN và GIANGVIEN đều được dùng) ---
        // TODO [GHÉP CODE PHI DƯƠNG]: Khi Phi Dương xong nhánh `duong-thongke`, thay dòng dưới bằng:
        // JPanel pnlThongKe = new PanelThongKeBaoCao();
        JPanel pnlThongKe = taoPanelTam(
                "THỐNG KÊ & BÁO CÁO (XUẤT CSV)",
                "Phụ trách: Phi Dương (nhánh duong-thongke)",
                "Thay bằng: new PanelThongKeBaoCao()"
        );
        tabbedPane.addTab("Thống kê & Báo cáo", pnlThongKe);
    }

    /**
     * Tạo JPanel tạm (placeholder) cho các tab của thành viên khác chưa ghép.
     */
    private JPanel taoPanelTam(String tieuDe, String nguoiPhuTrach, String huongDanGhep) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(UITheme.BG_APP);

        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(Color.WHITE);
        box.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, UITheme.ORANGE_ACCENT),
                UITheme.createCardBorder(30, 50, 30, 50)
        ));

        JLabel lblTieuDe = new JLabel(tieuDe);
        lblTieuDe.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 20));
        lblTieuDe.setForeground(UITheme.NAVY_PRIMARY);
        lblTieuDe.setAlignmentX(CENTER_ALIGNMENT);

        JLabel lblPhuTrach = new JLabel(nguoiPhuTrach);
        lblPhuTrach.setFont(new Font(UITheme.FONT_FAMILY, Font.PLAIN, 15));
        lblPhuTrach.setForeground(UITheme.TEXT_DARK);
        lblPhuTrach.setAlignmentX(CENTER_ALIGNMENT);

        JLabel lblGhep = new JLabel(huongDanGhep);
        lblGhep.setFont(new Font("Consolas", Font.ITALIC, 13));
        lblGhep.setForeground(UITheme.TEXT_MUTED);
        lblGhep.setAlignmentX(CENTER_ALIGNMENT);

        box.add(lblTieuDe);
        box.add(Box.createVerticalStrut(12));
        box.add(lblPhuTrach);
        box.add(Box.createVerticalStrut(8));
        box.add(lblGhep);

        panel.add(box);
        return panel;
    }

    /**
     * Gắn sự kiện cho nút Đăng xuất.
     */
    private void ganSuKien() {
        btnDangXuat.addActionListener(e -> {
            int luaChon = JOptionPane.showConfirmDialog(this,
                    "Bạn có muốn đăng xuất khỏi tài khoản hiện tại?",
                    "Xác nhận đăng xuất",
                    JOptionPane.YES_NO_OPTION);
            if (luaChon == JOptionPane.YES_OPTION) {
                new FormDangNhap().setVisible(true);
                this.dispose();
            }
        });
    }
}
