package qlsv.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import qlsv.model.TaiKhoan;
import qlsv.util.DBConnection;

/**
 * Lớp DAO (Data Access Object) chuyên xử lý truy vấn CSDL cho bảng `tai_khoan`.
 * Tách riêng tầng dữ liệu (DAO) khỏi tầng giao diện (UI) giúp code gọn và dễ bảo trì.
 */
public class TaiKhoanDAO {

    /**
     * Kiểm tra thông tin đăng nhập từ MySQL.
     *
     * Lưu ý khi vấn đáp JDBC:
     * - Sử dụng `PreparedStatement` với dấu hỏi `?` thay vì nối chuỗi trực tiếp
     *   để chống tấn công SQL Injection (ví dụ nhập `' OR '1'='1`).
     * - Sử dụng `try-with-resources` để tự động đóng Connection, PreparedStatement và ResultSet,
     *   tránh rò rỉ kết nối (connection leak).
     *
     * @param tenDangNhap tên đăng nhập người dùng nhập vào
     * @param matKhau     mật khẩu người dùng nhập vào
     * @return đối tượng TaiKhoan nếu đăng nhập đúng, hoặc null nếu sai tài khoản/mật khẩu
     */
    public TaiKhoan kiemTraDangNhap(String tenDangNhap, String matKhau) {
        String sql = "SELECT ten_dang_nhap, mat_khau, ho_ten, vai_tro "
                   + "FROM tai_khoan "
                   + "WHERE ten_dang_nhap = ? AND mat_khau = ?";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return null;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                // Gán giá trị cho các tham số ? theo thứ tự (bắt đầu từ 1)
                ps.setString(1, tenDangNhap);
                ps.setString(2, matKhau);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        TaiKhoan tk = new TaiKhoan();
                        tk.setTenDangNhap(rs.getString("ten_dang_nhap"));
                        tk.setMatKhau(rs.getString("mat_khau"));
                        tk.setHoTen(rs.getString("ho_ten"));
                        tk.setVaiTro(rs.getString("vai_tro"));
                        return tk;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("[LỖI] Truy vấn đăng nhập thất bại: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
}
