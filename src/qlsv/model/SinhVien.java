package qlsv.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Lớp Model biểu diễn một Sinh viên trong hệ thống (ánh xạ bảng `sinh_vien`).
 *
 * Lưu ý khi vấn đáp OOP:
 * - Kế thừa (`extends`) từ lớp trừu tượng `Nguoi` do Hiệp viết, tái sử dụng `hoTen` và `email`.
 * - Gọi `super(hoTen, email)` trong constructor để khởi tạo phần dữ liệu của lớp cha.
 * - Ghi đè (`@Override`) phương thức trừu tượng `layThongTinTomTat()` để thể hiện tính Đa hình (Polymorphism).
 * - Đóng gói (Encapsulation) toàn bộ thuộc tính với phạm vi `private` và truy cập qua getter/setter.
 */
public class SinhVien extends Nguoi {

    // Hằng số giới tính khớp với cột ENUM('Nam', 'Nữ', 'Khác') trong MySQL
    public static final String GIOI_TINH_NAM = "Nam";
    public static final String GIOI_TINH_NU = "Nữ";
    public static final String GIOI_TINH_KHAC = "Khác";

    private static final DateTimeFormatter DINH_DANG_NGAY = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String maSV;
    private LocalDate ngaySinh;
    private String gioiTinh;
    private String lop;
    private String soDienThoai;

    /**
     * Constructor mặc định không tham số.
     */
    public SinhVien() {
        super();
        this.gioiTinh = GIOI_TINH_NAM;
    }

    /**
     * Constructor đầy đủ tham số.
     *
     * @param maSV        mã sinh viên (khóa chính, ví dụ: SV001)
     * @param hoTen       họ và tên đầy đủ (kế thừa từ Nguoi)
     * @param ngaySinh    ngày sinh
     * @param gioiTinh    giới tính ("Nam", "Nữ", "Khác")
     * @param lop         mã lớp sinh hoạt (ví dụ: CNTT01)
     * @param email       địa chỉ email (kế thừa từ Nguoi)
     * @param soDienThoai số điện thoại liên hệ (10 số)
     */
    public SinhVien(String maSV, String hoTen, LocalDate ngaySinh, String gioiTinh,
                    String lop, String email, String soDienThoai) {
        super(hoTen, email);
        this.maSV = maSV;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.lop = lop;
        this.soDienThoai = soDienThoai;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public LocalDate getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(LocalDate ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getLop() {
        return lop;
    }

    public void setLop(String lop) {
        this.lop = lop;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    /**
     * Trả về chuỗi ngày sinh theo định dạng Việt Nam (dd/MM/yyyy).
     */
    public String getNgaySinhFormatted() {
        return (ngaySinh != null) ? ngaySinh.format(DINH_DANG_NGAY) : "";
    }

    /**
     * Ghi đè phương thức trừu tượng từ lớp cha `Nguoi`.
     *
     * @return chuỗi tóm tắt thông tin sinh viên
     */
    @Override
    public String layThongTinTomTat() {
        return String.format("%s | %s | Lớp: %s | Email: %s",
                maSV != null ? maSV : "",
                hoTen != null ? hoTen : "",
                lop != null ? lop : "",
                email != null ? email : "(chưa có)");
    }

    /**
     * Dùng để hiển thị gọn gàng khi đổ danh sách SinhVien vào JComboBox (module Điểm của Quỳnh).
     */
    @Override
    public String toString() {
        if (maSV == null && hoTen == null) {
            return "";
        }
        if (lop != null && !lop.trim().isEmpty()) {
            return maSV + " - " + hoTen + " (" + lop + ")";
        }
        return maSV + " - " + hoTen;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SinhVien)) {
            return false;
        }
        SinhVien other = (SinhVien) obj;
        if (this.maSV == null || other.maSV == null) {
            return false;
        }
        return this.maSV.trim().equalsIgnoreCase(other.maSV.trim());
    }

    @Override
    public int hashCode() {
        return Objects.hash(maSV == null ? null : maSV.trim().toLowerCase());
    }
}
