package qlsv.model;

/**
 * Lớp Model biểu diễn một tài khoản đăng nhập hệ thống (ánh xạ bảng `tai_khoan`).
 */
public class TaiKhoan {

    // Hằng số định nghĩa các vai trò chuẩn trong hệ thống, tránh gõ sai chuỗi khi so sánh
    public static final String VAI_TRO_ADMIN = "ADMIN";
    public static final String VAI_TRO_GIANG_VIEN = "GIANGVIEN";

    private String tenDangNhap;
    private String matKhau;
    private String hoTen;
    private String vaiTro; // "ADMIN" hoặc "GIANGVIEN"

    public TaiKhoan() {
    }

    public TaiKhoan(String tenDangNhap, String matKhau, String hoTen, String vaiTro) {
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.hoTen = hoTen;
        this.vaiTro = vaiTro;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getVaiTro() {
        return vaiTro;
    }

    public void setVaiTro(String vaiTro) {
        this.vaiTro = vaiTro;
    }

    /**
     * Hàm tiện ích kiểm tra nhanh tài khoản hiện tại có phải ADMIN hay không.
     */
    public boolean laAdmin() {
        return VAI_TRO_ADMIN.equalsIgnoreCase(this.vaiTro);
    }

    @Override
    public String toString() {
        return hoTen + " (" + vaiTro + ")";
    }
}
