package qlsv.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import qlsv.model.SinhVien;
import qlsv.util.DBConnection;
import qlsv.util.Validator;

/**
 * Lớp DAO (Data Access Object) chuyên xử lý truy vấn CSDL cho bảng `sinh_vien`.
 *
 * Chức năng chính:
 * - Lấy toàn bộ danh sách sinh viên (Quỳnh cũng dùng để đổ vào ComboBox nhập điểm).
 * - Thêm, sửa, xóa sinh viên (có kiểm tra và lưu thật vào MySQL).
 * - Tìm kiếm theo mã SV, họ tên hoặc lớp.
 * - Sắp xếp theo tên, họ tên, mã SV, lớp hoặc ngày sinh (dùng whitelist chống SQL Injection).
 */
public class SinhVienDAO {

    // Lưu thông báo lỗi gần nhất để tầng UI hiển thị nguyên nhân rõ ràng cho người dùng
    private String thongBaoLoiGanNhat = "";

    public String getThongBaoLoiGanNhat() {
        return thongBaoLoiGanNhat;
    }

    /**
     * Lấy toàn bộ danh sách sinh viên từ MySQL, sắp xếp mặc định theo mã sinh viên tăng dần.
     *
     * @return danh sách SinhVien (trả về danh sách rỗng nếu chưa có dữ liệu hoặc lỗi kết nối)
     */
    public List<SinhVien> layTatCa() {
        return sapXep("MA_ASC");
    }

    /**
     * Thêm mới một sinh viên vào bảng `sinh_vien`.
     *
     * @param sv đối tượng SinhVien cần thêm
     * @return true nếu thêm thành công, false nếu thất bại
     */
    public boolean them(SinhVien sv) {
        thongBaoLoiGanNhat = "";
        if (sv == null || Validator.laChuoiRong(sv.getMaSV())
                || Validator.laChuoiRong(sv.getHoTen())
                || sv.getNgaySinh() == null
                || Validator.laChuoiRong(sv.getLop())) {
            thongBaoLoiGanNhat = "Thông tin sinh viên bắt buộc chưa đầy đủ!";
            return false;
        }

        String sql = "INSERT INTO sinh_vien "
                + "(ma_sv, ho_ten, ngay_sinh, gioi_tinh, lop, email, so_dien_thoai) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                thongBaoLoiGanNhat = "Không thể kết nối tới MySQL. Hãy kiểm tra dịch vụ MySQL và DBConnection.java!";
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, sv.getMaSV().trim().toUpperCase());
                ps.setString(2, sv.getHoTen().trim());
                ps.setDate(3, Date.valueOf(sv.getNgaySinh()));
                ps.setString(4, chuanHoaGioiTinh(sv.getGioiTinh()));
                ps.setString(5, sv.getLop().trim().toUpperCase());
                ganChuoiCoTheNull(ps, 6, sv.getEmail());
                ganChuoiCoTheNull(ps, 7, sv.getSoDienThoai());

                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            thongBaoLoiGanNhat = dienGiaiLoiSQL(e, "Thêm sinh viên thất bại");
            System.err.println("[LỖI] " + thongBaoLoiGanNhat + " (" + e.getMessage() + ")");
            return false;
        }
    }

    /**
     * Cập nhật thông tin một sinh viên theo mã sinh viên (`ma_sv`).
     *
     * @param sv đối tượng SinhVien chứa thông tin mới
     * @return true nếu cập nhật thành công, false nếu thất bại
     */
    public boolean sua(SinhVien sv) {
        thongBaoLoiGanNhat = "";
        if (sv == null || Validator.laChuoiRong(sv.getMaSV())
                || Validator.laChuoiRong(sv.getHoTen())
                || sv.getNgaySinh() == null
                || Validator.laChuoiRong(sv.getLop())) {
            thongBaoLoiGanNhat = "Thông tin sinh viên bắt buộc chưa đầy đủ!";
            return false;
        }

        String sql = "UPDATE sinh_vien "
                + "SET ho_ten = ?, ngay_sinh = ?, gioi_tinh = ?, lop = ?, email = ?, so_dien_thoai = ? "
                + "WHERE ma_sv = ?";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                thongBaoLoiGanNhat = "Không thể kết nối tới MySQL. Hãy kiểm tra dịch vụ MySQL và DBConnection.java!";
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, sv.getHoTen().trim());
                ps.setDate(2, Date.valueOf(sv.getNgaySinh()));
                ps.setString(3, chuanHoaGioiTinh(sv.getGioiTinh()));
                ps.setString(4, sv.getLop().trim().toUpperCase());
                ganChuoiCoTheNull(ps, 5, sv.getEmail());
                ganChuoiCoTheNull(ps, 6, sv.getSoDienThoai());
                ps.setString(7, sv.getMaSV().trim());

                int rows = ps.executeUpdate();
                if (rows == 0) {
                    thongBaoLoiGanNhat = "Không tìm thấy sinh viên có mã: " + sv.getMaSV();
                }
                return rows > 0;
            }
        } catch (SQLException e) {
            thongBaoLoiGanNhat = dienGiaiLoiSQL(e, "Cập nhật sinh viên thất bại");
            System.err.println("[LỖI] " + thongBaoLoiGanNhat + " (" + e.getMessage() + ")");
            return false;
        }
    }

    /**
     * Xóa một sinh viên theo mã sinh viên.
     * Lưu ý: khóa ngoại `bang_diem.ma_sv` có `ON DELETE CASCADE` nên điểm của SV cũng sẽ tự xóa theo.
     *
     * @param maSV mã sinh viên cần xóa
     * @return true nếu xóa thành công, false nếu không tìm thấy hoặc lỗi CSDL
     */
    public boolean xoa(String maSV) {
        thongBaoLoiGanNhat = "";
        if (Validator.laChuoiRong(maSV)) {
            thongBaoLoiGanNhat = "Mã sinh viên cần xóa không được để trống!";
            return false;
        }

        String sql = "DELETE FROM sinh_vien WHERE ma_sv = ?";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                thongBaoLoiGanNhat = "Không thể kết nối tới MySQL. Hãy kiểm tra dịch vụ MySQL và DBConnection.java!";
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, maSV.trim());
                int rows = ps.executeUpdate();
                if (rows == 0) {
                    thongBaoLoiGanNhat = "Không tìm thấy sinh viên có mã: " + maSV;
                }
                return rows > 0;
            }
        } catch (SQLException e) {
            thongBaoLoiGanNhat = dienGiaiLoiSQL(e, "Xóa sinh viên thất bại");
            System.err.println("[LỖI] " + thongBaoLoiGanNhat + " (" + e.getMessage() + ")");
            return false;
        }
    }

    /**
     * Tìm chính xác một sinh viên theo mã sinh viên.
     *
     * @param maSV mã sinh viên cần tìm
     * @return đối tượng SinhVien nếu tìm thấy, hoặc null nếu không tồn tại / lỗi
     */
    public SinhVien timTheoMa(String maSV) {
        thongBaoLoiGanNhat = "";
        if (Validator.laChuoiRong(maSV)) {
            return null;
        }

        String sql = "SELECT ma_sv, ho_ten, ngay_sinh, gioi_tinh, lop, email, so_dien_thoai "
                + "FROM sinh_vien WHERE ma_sv = ?";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                thongBaoLoiGanNhat = "Không thể kết nối tới MySQL.";
                return null;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, maSV.trim());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return anhXaResultSet(rs);
                    }
                }
            }
        } catch (SQLException e) {
            thongBaoLoiGanNhat = dienGiaiLoiSQL(e, "Tìm sinh viên theo mã thất bại");
            System.err.println("[LỖI] " + thongBaoLoiGanNhat + " (" + e.getMessage() + ")");
        }
        return null;
    }

    /**
     * Tìm kiếm sinh viên theo từ khóa (khớp gần đúng theo mã SV, họ tên hoặc lớp).
     *
     * @param tuKhoa từ khóa tìm kiếm (nếu rỗng sẽ trả về toàn bộ danh sách)
     * @return danh sách sinh viên phù hợp
     */
    public List<SinhVien> timKiem(String tuKhoa) {
        return timKiemVaSapXep(tuKhoa, "MA_ASC");
    }

    /**
     * Sắp xếp toàn bộ danh sách sinh viên theo tiêu chí cho trước.
     * Dùng câu lệnh `switch` (whitelist) để ghép `ORDER BY` an toàn, tuyệt đối chống SQL Injection.
     *
     * @param tieuChi tiêu chí sắp xếp:
     *                "MA_ASC", "MA_DESC", "TEN_ASC", "TEN_DESC",
     *                "HOTEN_ASC", "HOTEN_DESC", "LOP_ASC", "LOP_DESC",
     *                "NGAYSINH_ASC", "NGAYSINH_DESC"
     * @return danh sách sinh viên đã sắp xếp
     */
    public List<SinhVien> sapXep(String tieuChi) {
        return timKiemVaSapXep("", tieuChi);
    }

    /**
     * Kết hợp tìm kiếm (theo mã SV / họ tên / lớp) và sắp xếp cùng lúc trên MySQL.
     *
     * @param tuKhoa  từ khóa tìm kiếm (rỗng = lấy tất cả)
     * @param tieuChi tiêu chí sắp xếp
     * @return danh sách sinh viên thỏa điều kiện
     */
    public List<SinhVien> timKiemVaSapXep(String tuKhoa, String tieuChi) {
        thongBaoLoiGanNhat = "";
        List<SinhVien> danhSach = new ArrayList<>();
        String orderBy = chuyenTieuChiThanhOrderBy(tieuChi);

        boolean coTuKhoa = !Validator.laChuoiRong(tuKhoa);
        StringBuilder sql = new StringBuilder(
                "SELECT ma_sv, ho_ten, ngay_sinh, gioi_tinh, lop, email, so_dien_thoai FROM sinh_vien "
        );
        if (coTuKhoa) {
            sql.append("WHERE ma_sv LIKE ? OR ho_ten LIKE ? OR lop LIKE ? ");
        }
        sql.append("ORDER BY ").append(orderBy);

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                thongBaoLoiGanNhat = "Không thể kết nối tới MySQL. Hãy kiểm tra dịch vụ MySQL và DBConnection.java!";
                return danhSach;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
                if (coTuKhoa) {
                    String pattern = "%" + tuKhoa.trim() + "%";
                    ps.setString(1, pattern);
                    ps.setString(2, pattern);
                    ps.setString(3, pattern);
                }

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        danhSach.add(anhXaResultSet(rs));
                    }
                }
            }
        } catch (SQLException e) {
            thongBaoLoiGanNhat = dienGiaiLoiSQL(e, "Truy vấn danh sách sinh viên thất bại");
            System.err.println("[LỖI] " + thongBaoLoiGanNhat + " (" + e.getMessage() + ")");
        }
        return danhSach;
    }

    /**
     * Kiểm tra mã sinh viên đã tồn tại trong CSDL hay chưa.
     */
    public boolean kiemTraTrungMa(String maSV) {
        return timTheoMa(maSV) != null;
    }

    /**
     * Kiểm tra email đã được sử dụng bởi sinh viên khác hay chưa.
     *
     * @param email       email cần kiểm tra
     * @param maSVLoaiTru mã sinh viên đang sửa (bỏ qua chính SV đó); truyền null khi thêm mới
     * @return true nếu email đã bị trùng với SV khác
     */
    public boolean kiemTraTrungEmail(String email, String maSVLoaiTru) {
        if (Validator.laChuoiRong(email)) {
            return false;
        }

        boolean loaiTru = !Validator.laChuoiRong(maSVLoaiTru);
        String sql = loaiTru
                ? "SELECT COUNT(*) FROM sinh_vien WHERE LOWER(email) = LOWER(?) AND ma_sv <> ?"
                : "SELECT COUNT(*) FROM sinh_vien WHERE LOWER(email) = LOWER(?)";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, email.trim());
                if (loaiTru) {
                    ps.setString(2, maSVLoaiTru.trim());
                }
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt(1) > 0;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("[LỖI] Kiểm tra trùng email thất bại: " + e.getMessage());
        }
        return false;
    }

    /**
     * Lấy danh sách tên các lớp đang có sinh viên trong hệ thống.
     */
    public List<String> layDanhSachLop() {
        List<String> dsLop = new ArrayList<>();
        String sql = "SELECT DISTINCT lop FROM sinh_vien ORDER BY lop ASC";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return dsLop;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String lop = rs.getString("lop");
                    if (!Validator.laChuoiRong(lop)) {
                        dsLop.add(lop);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("[LỖI] Lấy danh sách lớp thất bại: " + e.getMessage());
        }
        return dsLop;
    }

    // ==================== CÁC HÀM HỖ TRỢ NỘI BỘ ====================

    /**
     * Ánh xạ 1 dòng kết quả ResultSet sang đối tượng SinhVien.
     */
    private SinhVien anhXaResultSet(ResultSet rs) throws SQLException {
        SinhVien sv = new SinhVien();
        sv.setMaSV(rs.getString("ma_sv"));
        sv.setHoTen(rs.getString("ho_ten"));

        Date ngaySinhSQL = rs.getDate("ngay_sinh");
        if (ngaySinhSQL != null) {
            sv.setNgaySinh(ngaySinhSQL.toLocalDate());
        }

        sv.setGioiTinh(rs.getString("gioi_tinh"));
        sv.setLop(rs.getString("lop"));
        sv.setEmail(rs.getString("email"));
        sv.setSoDienThoai(rs.getString("so_dien_thoai"));
        return sv;
    }

    /**
     * Chuyển mã tiêu chí sắp xếp sang mệnh đề ORDER BY hợp lệ (whitelist chống SQL Injection).
     */
    private String chuyenTieuChiThanhOrderBy(String tieuChi) {
        if (tieuChi == null) {
            return "ma_sv ASC";
        }
        switch (tieuChi.trim().toUpperCase()) {
            case "MA_DESC":
                return "ma_sv DESC";
            case "TEN_ASC":
                // Sắp xếp theo tên riêng (từ cuối cùng trong họ tên tiếng Việt), trùng tên xét tiếp họ tên
                return "SUBSTRING_INDEX(TRIM(ho_ten), ' ', -1) ASC, ho_ten ASC, ma_sv ASC";
            case "TEN_DESC":
                return "SUBSTRING_INDEX(TRIM(ho_ten), ' ', -1) DESC, ho_ten DESC, ma_sv DESC";
            case "HOTEN_ASC":
                return "ho_ten ASC, ma_sv ASC";
            case "HOTEN_DESC":
                return "ho_ten DESC, ma_sv DESC";
            case "LOP_ASC":
                return "lop ASC, ma_sv ASC";
            case "LOP_DESC":
                return "lop DESC, ma_sv ASC";
            case "NGAYSINH_ASC":
                return "ngay_sinh ASC, ma_sv ASC";
            case "NGAYSINH_DESC":
                return "ngay_sinh DESC, ma_sv ASC";
            case "MA_ASC":
            default:
                return "ma_sv ASC";
        }
    }

    /**
     * Chuẩn hóa giá trị giới tính khớp với ENUM('Nam', 'Nữ', 'Khác') trong MySQL.
     */
    private String chuanHoaGioiTinh(String gioiTinh) {
        if (SinhVien.GIOI_TINH_NU.equalsIgnoreCase(gioiTinh)) {
            return SinhVien.GIOI_TINH_NU;
        }
        if (SinhVien.GIOI_TINH_KHAC.equalsIgnoreCase(gioiTinh)) {
            return SinhVien.GIOI_TINH_KHAC;
        }
        return SinhVien.GIOI_TINH_NAM;
    }

    /**
     * Gán chuỗi có thể null vào PreparedStatement (tránh trùng UNIQUE email khi để trống nhiều SV).
     */
    private void ganChuoiCoTheNull(PreparedStatement ps, int index, String value) throws SQLException {
        if (Validator.laChuoiRong(value)) {
            ps.setNull(index, Types.VARCHAR);
        } else {
            ps.setString(index, value.trim());
        }
    }

    /**
     * Diễn giải mã lỗi MySQL sang thông báo tiếng Việt thân thiện cho người dùng.
     */
    private String dienGiaiLoiSQL(SQLException e, String macDinh) {
        if (e.getErrorCode() == 1062) {
            String msg = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if (msg.contains("email")) {
                return "Email này đã tồn tại trên hệ thống!";
            }
            return "Mã sinh viên đã tồn tại trên hệ thống!";
        }
        return macDinh + ": " + e.getMessage();
    }
}
