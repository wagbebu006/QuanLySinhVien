package qlsv.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import qlsv.dao.SinhVienDAO;
import qlsv.model.SinhVien;
import qlsv.util.UITheme;
import qlsv.util.Validator;

/**
 * Panel Quản lý Sinh viên (Thiết kế tương thích NetBeans GUI Builder - đi kèm file `.form`).
 *
 * Chức năng hoàn chỉnh:
 * - Thêm, Sửa, Xóa, Làm mới thông tin sinh viên (lưu thật vào MySQL qua SinhVienDAO).
 * - Kiểm tra dữ liệu đầu vào chặt chẽ bằng lớp Validator (bắt lỗi rỗng, sai email, sai SĐT 10 số,
 *   sai ngày sinh, trùng mã SV, trùng email, hỏi xác nhận trước khi xóa).
 * - Tìm kiếm theo thời gian thực (mã SV / họ tên / lớp) kết hợp Sắp xếp theo nhiều tiêu chí.
 * - Hiển thị bảng JTable hiện đại, logo Trường ĐH Công nghệ GTVT (UTT) và thẻ thống kê nhanh.
 */
public class PanelQuanLySinhVien extends javax.swing.JPanel {

    private static final long serialVersionUID = 1L;

    // Lưu mã tiêu chí tương ứng với từng mục trong ComboBox sắp xếp
    private static final String[] MA_SAP_XEP = {
        "MA_ASC",
        "MA_DESC",
        "TEN_ASC",
        "TEN_DESC",
        "HOTEN_ASC",
        "LOP_ASC",
        "NGAYSINH_ASC",
        "NGAYSINH_DESC"
    };

    private final SinhVienDAO sinhVienDAO;
    private DefaultTableModel tableModel;
    private boolean dangChonSua = false;
    private String maSVDangChon = null;

    /**
     * Khởi tạo Panel và tải dữ liệu sinh viên từ MySQL.
     */
    public PanelQuanLySinhVien() {
        this(true);
    }

    /**
     * Constructor mở rộng cho phép tắt tải DB tự động khi xem trước hoặc chạy kiểm thử giao diện.
     */
    public PanelQuanLySinhVien(boolean taiDuLieuNgay) {
        this.sinhVienDAO = new SinhVienDAO();
        initComponents();
        cauHinhGiaoDien();
        ganSuKien();
        datCheDoThemMoi();
        if (taiDuLieuNgay) {
            taiLaiDanhSach();
        }
    }

    /**
     * Code sinh khung giao diện chuẩn tương thích NetBeans GUI Builder (.form).
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlHeader = new javax.swing.JPanel();
        pnlHeaderLeft = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        pnlTitleGroup = new javax.swing.JPanel();
        lblTieuDe = new javax.swing.JLabel();
        lblPhuDe = new javax.swing.JLabel();
        pnlStats = new javax.swing.JPanel();
        pnlCardTongSV = new javax.swing.JPanel();
        lblValTongSV = new javax.swing.JLabel();
        lblCapTongSV = new javax.swing.JLabel();
        pnlCardNamNu = new javax.swing.JPanel();
        lblValNamNu = new javax.swing.JLabel();
        lblCapNamNu = new javax.swing.JLabel();
        pnlCardSoLop = new javax.swing.JPanel();
        lblValSoLop = new javax.swing.JLabel();
        lblCapSoLop = new javax.swing.JLabel();
        pnlNoiDung = new javax.swing.JPanel();
        pnlTopZone = new javax.swing.JPanel();
        pnlFormCard = new javax.swing.JPanel();
        pnlFormTitle = new javax.swing.JPanel();
        lblFormAccent = new javax.swing.JLabel();
        lblFormHeader = new javax.swing.JLabel();
        lblCheDo = new javax.swing.JLabel();
        pnlInputs = new javax.swing.JPanel();
        lblMaSV = new javax.swing.JLabel();
        txtMaSV = new javax.swing.JTextField();
        lblHoTen = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        lblNgaySinh = new javax.swing.JLabel();
        txtNgaySinh = new javax.swing.JTextField();
        lblGioiTinh = new javax.swing.JLabel();
        cboGioiTinh = new javax.swing.JComboBox<>();
        lblLop = new javax.swing.JLabel();
        txtLop = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblSoDienThoai = new javax.swing.JLabel();
        txtSoDienThoai = new javax.swing.JTextField();
        lblGoiY = new javax.swing.JLabel();
        pnlNut = new javax.swing.JPanel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        pnlToolbar = new javax.swing.JPanel();
        pnlTimKiemLeft = new javax.swing.JPanel();
        lblTimKiem = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnTimKiem = new javax.swing.JButton();
        btnTaiLai = new javax.swing.JButton();
        pnlSapXepRight = new javax.swing.JPanel();
        lblSapXep = new javax.swing.JLabel();
        cboSapXep = new javax.swing.JComboBox<>();
        pnlTableCard = new javax.swing.JPanel();
        scrSinhVien = new javax.swing.JScrollPane();
        tblSinhVien = new javax.swing.JTable();
        pnlStatusBar = new javax.swing.JPanel();
        lblTrangThai = new javax.swing.JLabel();
        lblHuongDan = new javax.swing.JLabel();

        setBackground(new java.awt.Color(244, 246, 250));
        setLayout(new java.awt.BorderLayout(0, 0));

        pnlHeader.setBackground(new java.awt.Color(38, 38, 96));
        pnlHeader.setLayout(new java.awt.BorderLayout(12, 0));

        pnlHeaderLeft.setOpaque(false);
        pnlHeaderLeft.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 14, 0));

        lblLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogo.setPreferredSize(new java.awt.Dimension(56, 48));
        pnlHeaderLeft.add(lblLogo);

        pnlTitleGroup.setOpaque(false);
        pnlTitleGroup.setLayout(new javax.swing.BoxLayout(pnlTitleGroup, javax.swing.BoxLayout.Y_AXIS));

        lblTieuDe.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        lblTieuDe.setForeground(new java.awt.Color(255, 255, 255));
        lblTieuDe.setText("QUẢN LÝ SINH VIÊN");
        pnlTitleGroup.add(lblTieuDe);

        lblPhuDe.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblPhuDe.setForeground(new java.awt.Color(255, 214, 165));
        lblPhuDe.setText("Trường Đại học Công nghệ Giao thông Vận tải (UTT)  •  Tìm kiếm & Sắp xếp");
        pnlTitleGroup.add(lblPhuDe);

        pnlHeaderLeft.add(pnlTitleGroup);

        pnlHeader.add(pnlHeaderLeft, java.awt.BorderLayout.WEST);

        pnlStats.setOpaque(false);
        pnlStats.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 4));

        pnlCardTongSV.setBackground(new java.awt.Color(52, 52, 118));
        pnlCardTongSV.setLayout(new java.awt.GridLayout(2, 1, 0, 1));

        lblValTongSV.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblValTongSV.setForeground(new java.awt.Color(246, 146, 33));
        lblValTongSV.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValTongSV.setText("0");
        pnlCardTongSV.add(lblValTongSV);

        lblCapTongSV.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblCapTongSV.setForeground(new java.awt.Color(220, 225, 245));
        lblCapTongSV.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCapTongSV.setText("Tổng sinh viên");
        pnlCardTongSV.add(lblCapTongSV);

        pnlStats.add(pnlCardTongSV);

        pnlCardNamNu.setBackground(new java.awt.Color(52, 52, 118));
        pnlCardNamNu.setLayout(new java.awt.GridLayout(2, 1, 0, 1));

        lblValNamNu.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblValNamNu.setForeground(new java.awt.Color(255, 255, 255));
        lblValNamNu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValNamNu.setText("0 / 0");
        pnlCardNamNu.add(lblValNamNu);

        lblCapNamNu.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblCapNamNu.setForeground(new java.awt.Color(220, 225, 245));
        lblCapNamNu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCapNamNu.setText("Nam / Nữ");
        pnlCardNamNu.add(lblCapNamNu);

        pnlStats.add(pnlCardNamNu);

        pnlCardSoLop.setBackground(new java.awt.Color(52, 52, 118));
        pnlCardSoLop.setLayout(new java.awt.GridLayout(2, 1, 0, 1));

        lblValSoLop.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblValSoLop.setForeground(new java.awt.Color(255, 255, 255));
        lblValSoLop.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValSoLop.setText("0");
        pnlCardSoLop.add(lblValSoLop);

        lblCapSoLop.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblCapSoLop.setForeground(new java.awt.Color(220, 225, 245));
        lblCapSoLop.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCapSoLop.setText("Số lớp");
        pnlCardSoLop.add(lblCapSoLop);

        pnlStats.add(pnlCardSoLop);

        pnlHeader.add(pnlStats, java.awt.BorderLayout.EAST);

        add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlNoiDung.setOpaque(false);
        pnlNoiDung.setLayout(new java.awt.BorderLayout(0, 10));

        pnlTopZone.setOpaque(false);
        pnlTopZone.setLayout(new java.awt.BorderLayout(0, 10));

        pnlFormCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlFormCard.setLayout(new java.awt.BorderLayout(0, 8));

        pnlFormTitle.setOpaque(false);
        pnlFormTitle.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 2));

        lblFormAccent.setBackground(new java.awt.Color(246, 146, 33));
        lblFormAccent.setOpaque(true);
        lblFormAccent.setPreferredSize(new java.awt.Dimension(4, 18));
        pnlFormTitle.add(lblFormAccent);

        lblFormHeader.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblFormHeader.setForeground(new java.awt.Color(38, 38, 96));
        lblFormHeader.setText("THÔNG TIN SINH VIÊN");
        pnlFormTitle.add(lblFormHeader);

        lblCheDo.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblCheDo.setForeground(new java.awt.Color(224, 126, 16));
        lblCheDo.setText("•  Chế độ: Thêm mới");
        pnlFormTitle.add(lblCheDo);

        pnlFormCard.add(pnlFormTitle, java.awt.BorderLayout.NORTH);

        pnlInputs.setOpaque(false);
        pnlInputs.setLayout(new java.awt.GridBagLayout());

        lblMaSV.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblMaSV.setForeground(new java.awt.Color(33, 37, 56));
        lblMaSV.setText("Mã SV (*):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 6, 5, 8);
        pnlInputs.add(lblMaSV, gridBagConstraints);

        txtMaSV.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMaSV.setToolTipText("Ví dụ: SV001 (2-20 ký tự chữ, số, _, -)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 22);
        pnlInputs.add(txtMaSV, gridBagConstraints);

        lblHoTen.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblHoTen.setForeground(new java.awt.Color(33, 37, 56));
        lblHoTen.setText("Họ và tên (*):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 6, 5, 8);
        pnlInputs.add(lblHoTen, gridBagConstraints);

        txtHoTen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtHoTen.setToolTipText("Nhập đầy đủ họ và tên sinh viên");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 6);
        pnlInputs.add(txtHoTen, gridBagConstraints);

        lblNgaySinh.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNgaySinh.setForeground(new java.awt.Color(33, 37, 56));
        lblNgaySinh.setText("Ngày sinh (*):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 6, 5, 8);
        pnlInputs.add(lblNgaySinh, gridBagConstraints);

        txtNgaySinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNgaySinh.setToolTipText("Định dạng dd/MM/yyyy (ví dụ: 15/03/2005)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 22);
        pnlInputs.add(txtNgaySinh, gridBagConstraints);

        lblGioiTinh.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblGioiTinh.setForeground(new java.awt.Color(33, 37, 56));
        lblGioiTinh.setText("Giới tính:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 6, 5, 8);
        pnlInputs.add(lblGioiTinh, gridBagConstraints);

        cboGioiTinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboGioiTinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nam", "Nữ", "Khác" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 6);
        pnlInputs.add(cboGioiTinh, gridBagConstraints);

        lblLop.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblLop.setForeground(new java.awt.Color(33, 37, 56));
        lblLop.setText("Lớp (*):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 6, 5, 8);
        pnlInputs.add(lblLop, gridBagConstraints);

        txtLop.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtLop.setToolTipText("Ví dụ: 74DCTT21 hoặc CNTT01");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 22);
        pnlInputs.add(txtLop, gridBagConstraints);

        lblEmail.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblEmail.setForeground(new java.awt.Color(33, 37, 56));
        lblEmail.setText("Email:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 6, 5, 8);
        pnlInputs.add(lblEmail, gridBagConstraints);

        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtEmail.setToolTipText("Ví dụ: an.nv@utt.edu.vn");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 6);
        pnlInputs.add(txtEmail, gridBagConstraints);

        lblSoDienThoai.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblSoDienThoai.setForeground(new java.awt.Color(33, 37, 56));
        lblSoDienThoai.setText("Số điện thoại:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 6, 5, 8);
        pnlInputs.add(lblSoDienThoai, gridBagConstraints);

        txtSoDienThoai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtSoDienThoai.setToolTipText("Số điện thoại gồm 10 chữ số, bắt đầu bằng số 0");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 22);
        pnlInputs.add(txtSoDienThoai, gridBagConstraints);

        lblGoiY.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblGoiY.setForeground(new java.awt.Color(102, 110, 132));
        lblGoiY.setText("(*) Bắt buộc  •  Ngày sinh: dd/MM/yyyy  •  SĐT: 10 chữ số bắt đầu bằng 0");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 6, 5, 6);
        pnlInputs.add(lblGoiY, gridBagConstraints);

        pnlFormCard.add(pnlInputs, java.awt.BorderLayout.CENTER);

        pnlNut.setOpaque(false);
        pnlNut.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 12, 4));

        btnThem.setText("Thêm sinh viên");
        btnThem.setPreferredSize(new java.awt.Dimension(145, 35));
        pnlNut.add(btnThem);

        btnSua.setText("Cập nhật (Sửa)");
        btnSua.setPreferredSize(new java.awt.Dimension(145, 35));
        pnlNut.add(btnSua);

        btnXoa.setText("Xóa sinh viên");
        btnXoa.setPreferredSize(new java.awt.Dimension(135, 35));
        pnlNut.add(btnXoa);

        btnLamMoi.setText("Làm mới");
        btnLamMoi.setPreferredSize(new java.awt.Dimension(115, 35));
        pnlNut.add(btnLamMoi);

        pnlFormCard.add(pnlNut, java.awt.BorderLayout.SOUTH);

        pnlTopZone.add(pnlFormCard, java.awt.BorderLayout.CENTER);

        pnlToolbar.setBackground(new java.awt.Color(255, 255, 255));
        pnlToolbar.setLayout(new java.awt.BorderLayout(12, 0));

        pnlTimKiemLeft.setOpaque(false);
        pnlTimKiemLeft.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 2));

        lblTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTimKiem.setForeground(new java.awt.Color(38, 38, 96));
        lblTimKiem.setText("Tìm kiếm:");
        pnlTimKiemLeft.add(lblTimKiem);

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setToolTipText("Nhập mã sinh viên, họ tên hoặc lớp để tìm kiếm");
        txtTimKiem.setPreferredSize(new java.awt.Dimension(240, 32));
        pnlTimKiemLeft.add(txtTimKiem);

        btnTimKiem.setText("Tìm");
        btnTimKiem.setPreferredSize(new java.awt.Dimension(78, 32));
        pnlTimKiemLeft.add(btnTimKiem);

        btnTaiLai.setText("Tất cả");
        btnTaiLai.setPreferredSize(new java.awt.Dimension(82, 32));
        pnlTimKiemLeft.add(btnTaiLai);

        pnlToolbar.add(pnlTimKiemLeft, java.awt.BorderLayout.WEST);

        pnlSapXepRight.setOpaque(false);
        pnlSapXepRight.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 2));

        lblSapXep.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblSapXep.setForeground(new java.awt.Color(38, 38, 96));
        lblSapXep.setText("Sắp xếp theo:");
        pnlSapXepRight.add(lblSapXep);

        cboSapXep.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboSapXep.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mã SV (A → Z)", "Mã SV (Z → A)", "Tên (A → Z)", "Tên (Z → A)", "Họ tên (A → Z)", "Lớp (A → Z)", "Ngày sinh (Cũ → Mới)", "Ngày sinh (Mới → Cũ)" }));
        cboSapXep.setPreferredSize(new java.awt.Dimension(190, 32));
        pnlSapXepRight.add(cboSapXep);

        pnlToolbar.add(pnlSapXepRight, java.awt.BorderLayout.EAST);

        pnlTopZone.add(pnlToolbar, java.awt.BorderLayout.SOUTH);

        pnlNoiDung.add(pnlTopZone, java.awt.BorderLayout.NORTH);

        pnlTableCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlTableCard.setLayout(new java.awt.BorderLayout(0, 0));

        tblSinhVien.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblSinhVien.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã SV", "Họ và tên", "Ngày sinh", "Giới tính", "Lớp", "Email", "Số điện thoại"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblSinhVien.setRowHeight(28);
        tblSinhVien.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrSinhVien.setViewportView(tblSinhVien);

        pnlTableCard.add(scrSinhVien, java.awt.BorderLayout.CENTER);

        pnlNoiDung.add(pnlTableCard, java.awt.BorderLayout.CENTER);

        add(pnlNoiDung, java.awt.BorderLayout.CENTER);

        pnlStatusBar.setBackground(new java.awt.Color(236, 239, 246));
        pnlStatusBar.setLayout(new java.awt.BorderLayout(10, 0));

        lblTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblTrangThai.setForeground(new java.awt.Color(38, 38, 96));
        lblTrangThai.setText("Sẵn sàng");
        pnlStatusBar.add(lblTrangThai, java.awt.BorderLayout.WEST);

        lblHuongDan.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblHuongDan.setForeground(new java.awt.Color(102, 110, 132));
        lblHuongDan.setText("Mẹo: Nhấp chọn một dòng để sửa hoặc xóa");
        pnlStatusBar.add(lblHuongDan, java.awt.BorderLayout.EAST);

        add(pnlStatusBar, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Hoàn thiện phần thẩm mỹ (logo UTT, viền card, nút bo góc màu chuẩn UTT,
     * định dạng bảng JTable và các thẻ thống kê). Tách riêng khỏi initComponents()
     * để NetBeans GUI Builder không ghi đè khi mở Design View.
     */
    private void cauHinhGiaoDien() {
        // Bố cục lại nhóm tiêu đề header để không bao giờ bị cắt chữ trên Windows DPI cao
        pnlTitleGroup.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 16));
        lblTieuDe.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblPhuDe.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblPhuDe.setPreferredSize(new Dimension(470, 18));
        lblPhuDe.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        lblTieuDe.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

        // Header Navy + vạch cam UTT ở cạnh dưới
        pnlHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, UITheme.ORANGE_ACCENT),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)
        ));

        // Chèn logo Trường ĐH Công nghệ GTVT (UTT)
        ImageIcon logo = UITheme.loadIcon(UITheme.LOGO_EMBLEM_PATH, 48, 48);
        if (logo != null) {
            lblLogo.setIcon(logo);
            lblLogo.setText("");
        } else {
            lblLogo.setText("UTT");
            lblLogo.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 16));
            lblLogo.setForeground(UITheme.ORANGE_ACCENT);
        }

        // Bo viền cho 3 thẻ thống kê trên header
        javax.swing.border.Border statBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(88, 88, 162), 1),
                BorderFactory.createEmptyBorder(4, 14, 4, 14)
        );
        pnlCardTongSV.setBorder(statBorder);
        pnlCardNamNu.setBorder(statBorder);
        pnlCardSoLop.setBorder(statBorder);
        Dimension statSize = new Dimension(112, 48);
        pnlCardTongSV.setPreferredSize(statSize);
        pnlCardNamNu.setPreferredSize(statSize);
        pnlCardSoLop.setPreferredSize(statSize);

        // Khoảng cách và viền card nội dung
        pnlNoiDung.setBorder(BorderFactory.createEmptyBorder(12, 14, 10, 14));
        pnlFormCard.setBorder(UITheme.createCardBorder(10, 14, 10, 14));
        pnlToolbar.setBorder(UITheme.createCardBorder(6, 10, 6, 10));
        pnlTableCard.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_LIGHT, 1));
        pnlStatusBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.BORDER_LIGHT),
                BorderFactory.createEmptyBorder(5, 16, 5, 16)
        ));

        // Viền đẹp cho ô nhập liệu + đặt kích thước đều để 2 cột cân đối 50/50
        JTextField[] formFields = {txtMaSV, txtHoTen, txtNgaySinh, txtLop, txtEmail, txtSoDienThoai};
        for (JTextField field : formFields) {
            field.setBorder(UITheme.createInputBorder());
            field.setPreferredSize(new Dimension(220, 32));
            field.setMinimumSize(new Dimension(140, 32));
        }
        txtTimKiem.setBorder(UITheme.createInputBorder());
        txtTimKiem.setPreferredSize(new Dimension(245, 32));
        cboGioiTinh.setPreferredSize(new Dimension(220, 32));
        cboGioiTinh.setMinimumSize(new Dimension(140, 32));
        cboGioiTinh.setBackground(Color.WHITE);
        cboSapXep.setBackground(Color.WHITE);
        lblGoiY.setText("(*) Bắt buộc  •  Ngày: dd/MM/yyyy  •  SĐT: 10 số");
        lblGoiY.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 12));
        Dimension goiYSize = lblGoiY.getPreferredSize();
        lblGoiY.setPreferredSize(new Dimension(goiYSize.width + 45, goiYSize.height));
        lblCheDo.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 16));
        lblHuongDan.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 8));
        Dimension hdSize = lblHuongDan.getPreferredSize();
        lblHuongDan.setPreferredSize(new Dimension(hdSize.width + 36, hdSize.height));

        // Style nút bấm theo bảng màu UTT (hoạt động đẹp trên Windows L&F)
        UITheme.styleButton(btnThem, UITheme.NAVY_PRIMARY, UITheme.NAVY_LIGHT, Color.WHITE);
        UITheme.styleButton(btnSua, UITheme.ORANGE_ACCENT, UITheme.ORANGE_HOVER, Color.WHITE);
        UITheme.styleButton(btnXoa, UITheme.DANGER, UITheme.DANGER_HOVER, Color.WHITE);
        UITheme.styleButton(btnLamMoi, UITheme.NEUTRAL, UITheme.NEUTRAL_HOVER, Color.WHITE);
        UITheme.styleButton(btnTimKiem, UITheme.NAVY_PRIMARY, UITheme.NAVY_LIGHT, Color.WHITE);
        UITheme.styleButton(btnTaiLai, UITheme.NEUTRAL, UITheme.NEUTRAL_HOVER, Color.WHITE);

        // Cấu hình bảng JTable
        tableModel = (DefaultTableModel) tblSinhVien.getModel();
        tblSinhVien.setShowHorizontalLines(true);
        tblSinhVien.setShowVerticalLines(false);
        tblSinhVien.setGridColor(new Color(230, 234, 242));
        tblSinhVien.setIntercellSpacing(new Dimension(0, 1));
        tblSinhVien.setRowHeight(30);
        tblSinhVien.setSelectionBackground(UITheme.BG_SELECTION);
        tblSinhVien.setSelectionForeground(UITheme.NAVY_DARK);
        tblSinhVien.setFillsViewportHeight(true);
        tblSinhVien.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tblSinhVien.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        scrSinhVien.setBorder(BorderFactory.createEmptyBorder());
        scrSinhVien.getViewport().setBackground(Color.WHITE);

        // Header bảng màu Navy UTT
        JTableHeader header = tblSinhVien.getTableHeader();
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 34));
        header.setReorderingAllowed(false);
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);
                lbl.setBackground(UITheme.NAVY_PRIMARY);
                lbl.setForeground(Color.WHITE);
                lbl.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 13));
                lbl.setOpaque(true);
                lbl.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 2, 1, UITheme.ORANGE_ACCENT),
                        BorderFactory.createEmptyBorder(0, 8, 0, 8)
                ));
                if (column == 0 || column == 2 || column == 3 || column == 4 || column == 6) {
                    lbl.setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    lbl.setHorizontalAlignment(SwingConstants.LEFT);
                }
                return lbl;
            }
        });

        // Zebra striping cho từng dòng dữ liệu
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);
                if (isSelected) {
                    lbl.setBackground(UITheme.BG_SELECTION);
                    lbl.setForeground(UITheme.NAVY_DARK);
                } else {
                    lbl.setBackground((row % 2 == 0) ? Color.WHITE : UITheme.BG_ROW_ALT);
                    lbl.setForeground(UITheme.TEXT_DARK);
                }
                lbl.setFont(new Font(UITheme.FONT_FAMILY,
                        column == 0 ? Font.BOLD : Font.PLAIN, 13));
                lbl.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                if (column == 0 || column == 2 || column == 3 || column == 4 || column == 6) {
                    lbl.setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    lbl.setHorizontalAlignment(SwingConstants.LEFT);
                }
                return lbl;
            }
        };

        TableColumnModel cm = tblSinhVien.getColumnModel();
        int[] widths = {95, 200, 110, 85, 100, 215, 125};
        for (int i = 0; i < cm.getColumnCount(); i++) {
            cm.getColumn(i).setCellRenderer(cellRenderer);
            cm.getColumn(i).setPreferredWidth(widths[i]);
        }
    }

    /**
     * Gắn toàn bộ sự kiện cho nút bấm, bảng, ô tìm kiếm và ComboBox sắp xếp.
     */
    private void ganSuKien() {
        btnThem.addActionListener(e -> xuLyThem());
        btnSua.addActionListener(e -> xuLySua());
        btnXoa.addActionListener(e -> xuLyXoa());
        btnLamMoi.addActionListener(e -> lamMoiForm());

        btnTimKiem.addActionListener(e -> thucHienLocVaSapXep());
        btnTaiLai.addActionListener(e -> {
            txtTimKiem.setText("");
            cboSapXep.setSelectedIndex(0);
            taiLaiDanhSach();
        });

        cboSapXep.addActionListener(e -> thucHienLocVaSapXep());

        // Nhấn Enter trong ô tìm kiếm
        txtTimKiem.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    thucHienLocVaSapXep();
                }
            }
        });

        // Tìm kiếm trực tiếp khi gõ phím
        txtTimKiem.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                thucHienLocVaSapXep();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                thucHienLocVaSapXep();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                thucHienLocVaSapXep();
            }
        });

        // Chọn dòng trên JTable -> nạp thông tin lên form
        tblSinhVien.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                napDongDangChonLenForm();
            }
        });
        tblSinhVien.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblSinhVien.getSelectedRow() >= 0) {
                napDongDangChonLenForm();
            }
        });
    }

    /**
     * Tải lại toàn bộ danh sách sinh viên từ MySQL theo tiêu chí sắp xếp hiện tại.
     */
    public void taiLaiDanhSach() {
        String tuKhoa = txtTimKiem.getText().trim();
        String tieuChi = layMaTieuChiSapXep();
        List<SinhVien> danhSach = sinhVienDAO.timKiemVaSapXep(tuKhoa, tieuChi);
        hienThiDanhSach(danhSach);

        String loi = sinhVienDAO.getThongBaoLoiGanNhat();
        if (!Validator.laChuoiRong(loi)) {
            datTrangThai("[!] " + loi, UITheme.DANGER);
        } else if (!Validator.laChuoiRong(tuKhoa)) {
            datTrangThai("Tìm thấy " + danhSach.size() + " sinh viên khớp từ khóa \"" + tuKhoa + "\"",
                    UITheme.NAVY_PRIMARY);
        } else {
            datTrangThai("Đã tải thành công " + danhSach.size() + " sinh viên từ MySQL",
                    new Color(27, 94, 32));
        }
    }

    /**
     * Lọc và sắp xếp dữ liệu theo ô tìm kiếm và ComboBox hiện tại.
     */
    private void thucHienLocVaSapXep() {
        String tuKhoa = txtTimKiem.getText().trim();
        String tieuChi = layMaTieuChiSapXep();
        List<SinhVien> danhSach = sinhVienDAO.timKiemVaSapXep(tuKhoa, tieuChi);
        hienThiDanhSach(danhSach);

        String loi = sinhVienDAO.getThongBaoLoiGanNhat();
        if (!Validator.laChuoiRong(loi)) {
            datTrangThai("[!] " + loi, UITheme.DANGER);
        } else if (!Validator.laChuoiRong(tuKhoa)) {
            datTrangThai("Tìm thấy " + danhSach.size() + " sinh viên cho từ khóa \"" + tuKhoa + "\"",
                    UITheme.NAVY_PRIMARY);
        } else {
            datTrangThai("Đang hiển thị " + danhSach.size() + " sinh viên",
                    UITheme.NAVY_PRIMARY);
        }
    }

    /**
     * Đổ danh sách sinh viên lên JTable và cập nhật các thẻ thống kê nhanh.
     */
    public void hienThiDanhSach(List<SinhVien> danhSach) {
        tableModel.setRowCount(0);
        int soNam = 0;
        int soNu = 0;
        Set<String> tapLop = new HashSet<>();

        if (danhSach != null) {
            for (SinhVien sv : danhSach) {
                tableModel.addRow(new Object[]{
                    sv.getMaSV(),
                    sv.getHoTen(),
                    Validator.dinhDangNgay(sv.getNgaySinh()),
                    sv.getGioiTinh(),
                    sv.getLop(),
                    sv.getEmail() != null ? sv.getEmail() : "",
                    sv.getSoDienThoai() != null ? sv.getSoDienThoai() : ""
                });

                if (SinhVien.GIOI_TINH_NAM.equalsIgnoreCase(sv.getGioiTinh())) {
                    soNam++;
                } else if (SinhVien.GIOI_TINH_NU.equalsIgnoreCase(sv.getGioiTinh())) {
                    soNu++;
                }
                if (!Validator.laChuoiRong(sv.getLop())) {
                    tapLop.add(sv.getLop().trim().toUpperCase());
                }
            }
        }

        int tong = (danhSach != null) ? danhSach.size() : 0;
        lblValTongSV.setText(String.valueOf(tong));
        lblValNamNu.setText(soNam + " / " + soNu);
        lblValSoLop.setText(String.valueOf(tapLop.size()));
    }

    /**
     * Xử lý sự kiện Thêm mới sinh viên.
     */
    private void xuLyThem() {
        SinhVien sv = docVaKiemTraDuLieuForm(true);
        if (sv == null) {
            return;
        }

        // Kiểm tra trùng mã SV trước khi insert
        if (sinhVienDAO.kiemTraTrungMa(sv.getMaSV())) {
            JOptionPane.showMessageDialog(this,
                    "Mã sinh viên \"" + sv.getMaSV() + "\" đã tồn tại!\nVui lòng nhập mã khác.",
                    "Trùng mã sinh viên",
                    JOptionPane.ERROR_MESSAGE);
            txtMaSV.requestFocus();
            txtMaSV.selectAll();
            return;
        }

        // Kiểm tra trùng email (nếu có nhập)
        if (!Validator.laChuoiRong(sv.getEmail()) && sinhVienDAO.kiemTraTrungEmail(sv.getEmail(), null)) {
            JOptionPane.showMessageDialog(this,
                    "Email \"" + sv.getEmail() + "\" đã được sử dụng cho sinh viên khác!",
                    "Trùng email",
                    JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            txtEmail.selectAll();
            return;
        }

        if (sinhVienDAO.them(sv)) {
            JOptionPane.showMessageDialog(this,
                    "Thêm sinh viên \"" + sv.getHoTen() + "\" (" + sv.getMaSV() + ") thành công!",
                    "Thành công",
                    JOptionPane.INFORMATION_MESSAGE);
            lamMoiForm();
            taiLaiDanhSach();
            chonDongTheoMaSV(sv.getMaSV());
        } else {
            String loi = sinhVienDAO.getThongBaoLoiGanNhat();
            JOptionPane.showMessageDialog(this,
                    Validator.laChuoiRong(loi) ? "Không thể thêm sinh viên vào MySQL!" : loi,
                    "Thêm thất bại",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Xử lý sự kiện Cập nhật (Sửa) thông tin sinh viên đang chọn.
     */
    private void xuLySua() {
        if (!dangChonSua || Validator.laChuoiRong(maSVDangChon)) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn một sinh viên trong bảng trước khi sửa!",
                    "Chưa chọn sinh viên",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        SinhVien sv = docVaKiemTraDuLieuForm(false);
        if (sv == null) {
            return;
        }

        // Kiểm tra trùng email với sinh viên khác (loại trừ chính SV đang sửa)
        if (!Validator.laChuoiRong(sv.getEmail())
                && sinhVienDAO.kiemTraTrungEmail(sv.getEmail(), maSVDangChon)) {
            JOptionPane.showMessageDialog(this,
                    "Email \"" + sv.getEmail() + "\" đã được sử dụng cho sinh viên khác!",
                    "Trùng email",
                    JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            txtEmail.selectAll();
            return;
        }

        if (sinhVienDAO.sua(sv)) {
            String maCapNhat = sv.getMaSV();
            JOptionPane.showMessageDialog(this,
                    "Cập nhật thông tin sinh viên \"" + maCapNhat + "\" thành công!",
                    "Thành công",
                    JOptionPane.INFORMATION_MESSAGE);
            taiLaiDanhSach();
            chonDongTheoMaSV(maCapNhat);
        } else {
            String loi = sinhVienDAO.getThongBaoLoiGanNhat();
            JOptionPane.showMessageDialog(this,
                    Validator.laChuoiRong(loi) ? "Cập nhật sinh viên thất bại!" : loi,
                    "Lỗi cập nhật",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Xử lý sự kiện Xóa sinh viên (luôn hỏi xác nhận trước khi xóa).
     */
    private void xuLyXoa() {
        String maCanXoa = maSVDangChon;
        int selectedRow = tblSinhVien.getSelectedRow();
        if (Validator.laChuoiRong(maCanXoa) && selectedRow >= 0) {
            maCanXoa = String.valueOf(tableModel.getValueAt(selectedRow, 0));
        }
        if (Validator.laChuoiRong(maCanXoa)) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn một sinh viên trong bảng cần xóa!",
                    "Chưa chọn sinh viên",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String tenSV = txtHoTen.getText().trim();
        String thongDiep = "Bạn có chắc chắn muốn xóa sinh viên:\n"
                + "• Mã SV: " + maCanXoa + "\n"
                + (!Validator.laChuoiRong(tenSV) ? "• Họ tên: " + tenSV + "\n" : "")
                + "\nLưu ý: Toàn bộ điểm thi của sinh viên này (nếu có) cũng sẽ bị xóa!";

        int xacNhan = JOptionPane.showConfirmDialog(this,
                thongDiep,
                "Xác nhận xóa sinh viên",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (xacNhan != JOptionPane.YES_OPTION) {
            return;
        }

        if (sinhVienDAO.xoa(maCanXoa)) {
            JOptionPane.showMessageDialog(this,
                    "Đã xóa sinh viên \"" + maCanXoa + "\" thành công!",
                    "Thành công",
                    JOptionPane.INFORMATION_MESSAGE);
            lamMoiForm();
            taiLaiDanhSach();
        } else {
            String loi = sinhVienDAO.getThongBaoLoiGanNhat();
            JOptionPane.showMessageDialog(this,
                    Validator.laChuoiRong(loi) ? "Không thể xóa sinh viên khỏi MySQL!" : loi,
                    "Xóa thất bại",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Đọc dữ liệu từ các ô nhập liệu và kiểm tra hợp lệ bằng Validator.
     *
     * @param laThemMoi true nếu đang thêm mới, false nếu đang cập nhật
     * @return đối tượng SinhVien hợp lệ, hoặc null nếu dữ liệu chưa hợp lệ
     */
    private SinhVien docVaKiemTraDuLieuForm(boolean laThemMoi) {
        String maSV = txtMaSV.getText().trim().toUpperCase();
        String hoTen = txtHoTen.getText().trim();
        String ngaySinhStr = txtNgaySinh.getText().trim();
        String gioiTinh = String.valueOf(cboGioiTinh.getSelectedItem());
        String lop = txtLop.getText().trim().toUpperCase();
        String email = txtEmail.getText().trim();
        String soDienThoai = txtSoDienThoai.getText().trim();

        // 1. Mã SV
        if (Validator.laChuoiRong(maSV)) {
            hienCanhBao("Vui lòng nhập Mã sinh viên!", txtMaSV);
            return null;
        }
        if (laThemMoi && !Validator.laMaHopLe(maSV)) {
            hienCanhBao("Mã sinh viên chỉ gồm chữ không dấu, số, '_' hoặc '-' (2–20 ký tự)!\nVí dụ: SV001", txtMaSV);
            return null;
        }

        // 2. Họ tên
        if (Validator.laChuoiRong(hoTen)) {
            hienCanhBao("Vui lòng nhập Họ và tên sinh viên!", txtHoTen);
            return null;
        }

        // 3. Ngày sinh
        if (Validator.laChuoiRong(ngaySinhStr)) {
            hienCanhBao("Vui lòng nhập Ngày sinh (định dạng dd/MM/yyyy)!", txtNgaySinh);
            return null;
        }
        if (!Validator.laNgaySinhHopLe(ngaySinhStr)) {
            hienCanhBao("Ngày sinh không hợp lệ!\nĐịnh dạng đúng: dd/MM/yyyy (ví dụ: 15/03/2005) và không lớn hơn ngày hiện tại.",
                    txtNgaySinh);
            return null;
        }
        LocalDate ngaySinh = Validator.chuyenChuoiThanhNgay(ngaySinhStr);

        // 4. Lớp
        if (Validator.laChuoiRong(lop)) {
            hienCanhBao("Vui lòng nhập tên Lớp!", txtLop);
            return null;
        }

        // 5. Email (không bắt buộc, nhưng nếu nhập thì phải đúng định dạng)
        if (!Validator.laChuoiRong(email) && !Validator.laEmailHopLe(email)) {
            hienCanhBao("Email không đúng định dạng!\nVí dụ hợp lệ: an.nv@utt.edu.vn", txtEmail);
            return null;
        }

        // 6. Số điện thoại (không bắt buộc, nhưng nếu nhập thì phải đúng 10 chữ số bắt đầu bằng 0)
        if (!Validator.laChuoiRong(soDienThoai) && !Validator.laSoDienThoaiHopLe(soDienThoai)) {
            hienCanhBao("Số điện thoại phải gồm đúng 10 chữ số và bắt đầu bằng số 0!\nVí dụ: 0912345678",
                    txtSoDienThoai);
            return null;
        }

        return new SinhVien(maSV, hoTen, ngaySinh, gioiTinh, lop,
                Validator.laChuoiRong(email) ? null : email,
                Validator.laChuoiRong(soDienThoai) ? null : soDienThoai);
    }

    /**
     * Nạp dữ liệu từ dòng đang chọn trên JTable lên form để xem / sửa / xóa.
     */
    private void napDongDangChonLenForm() {
        int row = tblSinhVien.getSelectedRow();
        if (row < 0) {
            return;
        }
        String maSV = layGiaTriChuoi(row, 0);
        txtMaSV.setText(maSV);
        txtHoTen.setText(layGiaTriChuoi(row, 1));
        txtNgaySinh.setText(layGiaTriChuoi(row, 2));
        cboGioiTinh.setSelectedItem(layGiaTriChuoi(row, 3));
        txtLop.setText(layGiaTriChuoi(row, 4));
        txtEmail.setText(layGiaTriChuoi(row, 5));
        txtSoDienThoai.setText(layGiaTriChuoi(row, 6));

        datCheDoChinhSua(maSV);
    }

    /**
     * Xóa trắng các ô nhập và đưa form về chế độ Thêm mới.
     */
    private void lamMoiForm() {
        txtMaSV.setText("");
        txtHoTen.setText("");
        txtNgaySinh.setText("");
        cboGioiTinh.setSelectedIndex(0);
        txtLop.setText("");
        txtEmail.setText("");
        txtSoDienThoai.setText("");
        tblSinhVien.clearSelection();
        datCheDoThemMoi();
        txtMaSV.requestFocus();
    }

    private void datCheDoThemMoi() {
        dangChonSua = false;
        maSVDangChon = null;
        txtMaSV.setEditable(true);
        txtMaSV.setBackground(Color.WHITE);
        btnThem.setEnabled(true);
        btnSua.setEnabled(false);
        btnXoa.setEnabled(false);
        lblCheDo.setPreferredSize(null);
        lblCheDo.setText("•  Chế độ: Thêm mới");
        lblCheDo.setForeground(new Color(27, 94, 32));
        Dimension cdSize = lblCheDo.getPreferredSize();
        lblCheDo.setPreferredSize(new Dimension(cdSize.width + 24, cdSize.height));
    }

    private void datCheDoChinhSua(String maSV) {
        dangChonSua = true;
        maSVDangChon = maSV;
        txtMaSV.setEditable(false);
        txtMaSV.setBackground(UITheme.BG_READONLY);
        btnThem.setEnabled(false);
        btnSua.setEnabled(true);
        btnXoa.setEnabled(true);
        lblCheDo.setPreferredSize(null);
        lblCheDo.setText("•  Chế độ: Chỉnh sửa (" + maSV + ")");
        lblCheDo.setForeground(UITheme.ORANGE_HOVER);
        Dimension cdSize = lblCheDo.getPreferredSize();
        lblCheDo.setPreferredSize(new Dimension(cdSize.width + 24, cdSize.height));
    }

    private void chonDongTheoMaSV(String maSV) {
        if (Validator.laChuoiRong(maSV)) {
            return;
        }
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String maDong = String.valueOf(tableModel.getValueAt(i, 0));
            if (maSV.equalsIgnoreCase(maDong)) {
                tblSinhVien.setRowSelectionInterval(i, i);
                tblSinhVien.scrollRectToVisible(tblSinhVien.getCellRect(i, 0, true));
                break;
            }
        }
    }

    private String layMaTieuChiSapXep() {
        int idx = cboSapXep.getSelectedIndex();
        if (idx >= 0 && idx < MA_SAP_XEP.length) {
            return MA_SAP_XEP[idx];
        }
        return "MA_ASC";
    }

    private String layGiaTriChuoi(int row, int col) {
        Object val = tableModel.getValueAt(row, col);
        return (val != null) ? val.toString() : "";
    }

    private void hienCanhBao(String thongDiep, JTextField truongFocus) {
        JOptionPane.showMessageDialog(this, thongDiep, "Dữ liệu chưa hợp lệ", JOptionPane.WARNING_MESSAGE);
        if (truongFocus != null) {
            truongFocus.requestFocus();
            truongFocus.selectAll();
        }
    }

    private void datTrangThai(String noiDung, Color mauChu) {
        lblTrangThai.setText(noiDung);
        lblTrangThai.setForeground(mauChu);
    }

    /**
     * Hàm main tiện ích giúp chạy thử riêng PanelQuanLySinhVien (chuột phải -> Run File trên NetBeans).
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Bỏ qua nếu không đặt được Look & Feel
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Quản lý Sinh viên - UTT");
            UITheme.applyWindowIcon(frame);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1060, 680);
            frame.setMinimumSize(new Dimension(920, 600));
            frame.setLocationRelativeTo(null);
            frame.setContentPane(new PanelQuanLySinhVien());
            frame.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnTaiLai;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboGioiTinh;
    private javax.swing.JComboBox<String> cboSapXep;
    private javax.swing.JLabel lblCapNamNu;
    private javax.swing.JLabel lblCapSoLop;
    private javax.swing.JLabel lblCapTongSV;
    private javax.swing.JLabel lblCheDo;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFormAccent;
    private javax.swing.JLabel lblFormHeader;
    private javax.swing.JLabel lblGioiTinh;
    private javax.swing.JLabel lblGoiY;
    private javax.swing.JLabel lblHoTen;
    private javax.swing.JLabel lblHuongDan;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblLop;
    private javax.swing.JLabel lblMaSV;
    private javax.swing.JLabel lblNgaySinh;
    private javax.swing.JLabel lblPhuDe;
    private javax.swing.JLabel lblSapXep;
    private javax.swing.JLabel lblSoDienThoai;
    private javax.swing.JLabel lblTieuDe;
    private javax.swing.JLabel lblTimKiem;
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JLabel lblValNamNu;
    private javax.swing.JLabel lblValSoLop;
    private javax.swing.JLabel lblValTongSV;
    private javax.swing.JPanel pnlCardNamNu;
    private javax.swing.JPanel pnlCardSoLop;
    private javax.swing.JPanel pnlCardTongSV;
    private javax.swing.JPanel pnlFormCard;
    private javax.swing.JPanel pnlFormTitle;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlHeaderLeft;
    private javax.swing.JPanel pnlInputs;
    private javax.swing.JPanel pnlNoiDung;
    private javax.swing.JPanel pnlNut;
    private javax.swing.JPanel pnlSapXepRight;
    private javax.swing.JPanel pnlStats;
    private javax.swing.JPanel pnlStatusBar;
    private javax.swing.JPanel pnlTableCard;
    private javax.swing.JPanel pnlTimKiemLeft;
    private javax.swing.JPanel pnlTitleGroup;
    private javax.swing.JPanel pnlToolbar;
    private javax.swing.JPanel pnlTopZone;
    private javax.swing.JScrollPane scrSinhVien;
    private javax.swing.JTable tblSinhVien;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtLop;
    private javax.swing.JTextField txtMaSV;
    private javax.swing.JTextField txtNgaySinh;
    private javax.swing.JTextField txtSoDienThoai;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
