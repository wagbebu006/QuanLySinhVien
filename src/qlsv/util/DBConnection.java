package qlsv.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Lớp tiện ích quản lý kết nối tới cơ sở dữ liệu MySQL qua JDBC.
 * Cả nhóm dùng chung hàm DBConnection.getConnection() trong các lớp DAO.
 */
public class DBConnection {

    // === CẤU HÌNH KẾT NỐI MYSQL (mỗi thành viên có thể chỉnh cho khớp máy mình) ===
    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DB_NAME = "quan_ly_sinh_vien";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Đổi mật khẩu MySQL máy bạn tại đây (ví dụ: "123456")

    // Chuỗi kết nối JDBC (URL) hỗ trợ tiếng Việt UTF-8 và múi giờ Việt Nam
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME
            + "?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Ho_Chi_Minh";

    /**
     * Mở và trả về một đối tượng Connection mới tới MySQL.
     *
     * @return đối tượng Connection nếu thành công, hoặc null nếu thất bại
     */
    public static Connection getConnection() {
        try {
            // Nạp driver MySQL JDBC (từ JDBC 4.0 có thể tự nạp, nhưng viết tường minh
            // giúp dễ phát hiện lỗi ClassNotFoundException nếu quên thêm file .jar)
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("[LỖI] Không tìm thấy thư viện MySQL JDBC Driver!");
            System.err.println("-> Hãy kiểm tra đã thêm mysql-connector-j.jar vào Libraries của NetBeans chưa.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("[LỖI] Không thể kết nối tới MySQL! Kiểm tra lại Host/Port/User/Password hoặc đã bật MySQL chưa.");
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Hàm main nhỏ để test nhanh kết nối CSDL (chuột phải vào file này -> Run File trên NetBeans).
     */
    public static void main(String[] args) {
        System.out.println("Đang kiểm tra kết nối tới: " + URL);
        // Dùng try-with-resources để tự động đóng kết nối sau khi test xong
        try (Connection conn = getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println(">>> KẾT NỐI MYSQL THÀNH CÔNG! <<<");
                System.out.println("Database: " + conn.getCatalog());
            } else {
                System.err.println(">>> KẾT NỐI THẤT BẠI! <<<");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
