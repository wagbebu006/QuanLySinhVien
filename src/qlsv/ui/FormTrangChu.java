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
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import qlsv.model.TaiKhoan;

/**
 * Màn hình Trang chủ (Main Dashboard) của hệ thống Quản lý Sinh viên và Điểm.
 * Chức năng:
 * - Hiển thị thông tin người dùng đang đăng nhập & nút Đăng xuất.
 * - Tích hợp 4 module của các thành viên trong nhóm thông qua JTabbedPane.
 * - Phân quyền hiển thị tab theo vai trò (ADMIN / GIANGVIEN).
 */
public class FormTrangChu extends JFrame {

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
     * Dựng khung giao diện chính gồm thanh Header phía trên và JTabbedPane ở giữa.
     */
    private void khoiTaoGiaoDien() {
        setTitle("Hệ thống Quản lý Sinh viên và Điểm");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setMinimumSize(new Dimension(850, 550));
        setLocationRelativeTo(null); // Căn giữa màn hình

        JPanel pnlChinh = new JPanel(new BorderLayout());

        // ================= THANH TIÊU ĐỀ (HEADER) =================
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(new Color(25, 118, 210));
        pnlHeader.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));

        JLabel lblTenHeThong = new JLabel("QUẢN LÝ SINH VIÊN & ĐIỂM");
        lblTenHeThong.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTenHeThong.setForeground(Color.WHITE);
        pnlHeader.add(lblTenHeThong, BorderLayout.WEST);

        // Khu vực thông tin user + nút Đăng xuất ở góc phải
        JPanel pnlNguoiDung = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        pnlNguoiDung.setOpaque(false);

        String tenHienThi = (taiKhoanDangNhap != null) ? taiKhoanDangNhap.getHoTen() : "Khách";
        String vaiTroHienThi = (taiKhoanDangNhap != null) ? taiKhoanDangNhap.getVaiTro() : "N/A";

        lblThongTinNguoiDung = new JLabel("Xin chào: " + tenHienThi + "  |  Vai trò: " + vaiTroHienThi);
        lblThongTinNguoiDung.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblThongTinNguoiDung.setForeground(Color.WHITE);

        btnDangXuat = new JButton("Đăng xuất");
        btnDangXuat.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnDangXuat.setBackground(new Color(211, 47, 47));
        btnDangXuat.setForeground(Color.WHITE);
        btnDangXuat.setFocusPainted(false);

        pnlNguoiDung.add(lblThongTinNguoiDung);
        pnlNguoiDung.add(btnDangXuat);
        pnlHeader.add(pnlNguoiDung, BorderLayout.EAST);

        pnlChinh.add(pnlHeader, BorderLayout.NORTH);

        // ================= KHU VỰC CÁC TAB CHỨC NĂNG =================
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));
        pnlChinh.add(tabbedPane, BorderLayout.CENTER);

        setContentPane(pnlChinh);
    }

    /**
     * Thêm các tab chức năng dựa trên vai trò của tài khoản đang đăng nhập.
     *
     * Lưu ý khi vấn đáp về Phân quyền (Authorization):
     * - ADMIN: có toàn quyền truy cập đủ 4 tab (Sinh viên, Môn học, Điểm, Thống kê).
     * - GIANGVIEN: chỉ được phép thao tác trên tab Quản lý Điểm và Thống kê & Báo cáo;
     *   các tab quản trị danh mục (Sinh viên, Môn học) được ẩn đi để bảo vệ dữ liệu.
     */
    private void phanQuyenGiaoDien() {
        boolean laAdmin = (taiKhoanDangNhap != null && taiKhoanDangNhap.laAdmin());

        // --- TAB 1: QUẢN LÝ SINH VIÊN (Chỉ ADMIN được thấy) ---
        if (laAdmin) {
            // TODO [GHÉP CODE HƯNG]: Khi Hưng xong nhánh `hung-sinhvien`, thay dòng dưới bằng:
            // JPanel pnlSinhVien = new PanelQuanLySinhVien();
            JPanel pnlSinhVien = taoPanelTam(
                    "QUẢN LÝ SINH VIÊN",
                    "Phụ trách: Hưng (nhánh hung-sinhvien)",
                    "Thay bằng: new PanelQuanLySinhVien()"
            );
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
     * Tạo JPanel tạm (placeholder) để chương trình chạy kiểm thử được ngay
     * trước khi ghép các panel thật của 4 thành viên còn lại.
     */
    private JPanel taoPanelTam(String tieuDe, String nguoiPhuTrach, String huongDanGhep) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 247, 250));

        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(Color.WHITE);
        box.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 218, 226), 1),
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        ));

        JLabel lblTieuDe = new JLabel(tieuDe);
        lblTieuDe.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTieuDe.setForeground(new Color(25, 118, 210));
        lblTieuDe.setAlignmentX(CENTER_ALIGNMENT);

        JLabel lblPhuTrach = new JLabel(nguoiPhuTrach);
        lblPhuTrach.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblPhuTrach.setForeground(new Color(66, 66, 66));
        lblPhuTrach.setAlignmentX(CENTER_ALIGNMENT);

        JLabel lblGhep = new JLabel(huongDanGhep);
        lblGhep.setFont(new Font("Consolas", Font.ITALIC, 13));
        lblGhep.setForeground(new Color(120, 120, 120));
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
