package qlsv.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Pattern;

/**
 * Lớp tiện ích kiểm tra dữ liệu đầu vào dùng chung cho toàn bộ các module trong nhóm:
 * - Hưng dùng cho Quản lý Sinh viên (mã SV, họ tên, ngày sinh, email, SĐT)
 * - Quỳnh dùng cho Quản lý Điểm (điểm từ 0 đến 10)
 * - Long dùng cho Quản lý Môn học (chuỗi rỗng, số tín chỉ, hệ số 0-1)
 *
 * Tất cả các phương thức đều là `static` để gọi trực tiếp qua `Validator.tenHam(...)`
 * mà không cần khởi tạo đối tượng bằng `new Validator()`.
 */
public final class Validator {

    // Định dạng email phổ biến: phần tên hợp lệ @ tên miền . phần mở rộng (>= 2 ký tự)
    private static final Pattern PATTERN_EMAIL = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    // Số điện thoại Việt Nam chuẩn gồm đúng 10 chữ số và bắt đầu bằng số 0
    private static final Pattern PATTERN_SO_DIEN_THOAI = Pattern.compile(
            "^0\\d{9}$"
    );

    // Mã định danh (mã SV, mã môn học, mã lớp): chỉ gồm chữ cái, số, '_' hoặc '-', dài 2-20 ký tự
    private static final Pattern PATTERN_MA = Pattern.compile(
            "^[A-Za-z0-9_-]{2,20}$"
    );

    // Dùng 'uuuu' với ResolverStyle.STRICT để bắt chính xác các ngày không tồn tại (VD: 30/02/2005)
    private static final DateTimeFormatter DINH_DANG_VN = DateTimeFormatter
            .ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    private static final DateTimeFormatter DINH_DANG_ISO = DateTimeFormatter
            .ofPattern("uuuu-MM-dd")
            .withResolverStyle(ResolverStyle.STRICT);

    private static final DateTimeFormatter DINH_DANG_HIEN_THI = DateTimeFormatter
            .ofPattern("dd/MM/yyyy");

    // Constructor private để ngăn khởi tạo đối tượng từ bên ngoài
    private Validator() {
    }

    /**
     * Kiểm tra chuỗi có bị null, rỗng hoặc chỉ chứa khoảng trắng hay không.
     *
     * @param s chuỗi cần kiểm tra
     * @return true nếu chuỗi rỗng/null/chỉ có khoảng trắng; ngược lại false
     */
    public static boolean laChuoiRong(String s) {
        return s == null || s.trim().isEmpty();
    }

    /**
     * Kiểm tra định dạng email có hợp lệ hay không.
     *
     * @param email chuỗi email cần kiểm tra
     * @return true nếu đúng định dạng email; ngược lại false
     */
    public static boolean laEmailHopLe(String email) {
        if (laChuoiRong(email)) {
            return false;
        }
        String trimmed = email.trim();
        if (trimmed.length() > 100 || trimmed.contains("..")) {
            return false;
        }
        return PATTERN_EMAIL.matcher(trimmed).matches();
    }

    /**
     * Kiểm tra số điện thoại có đúng 10 chữ số (bắt đầu bằng số 0) hay không.
     *
     * @param soDienThoai chuỗi số điện thoại cần kiểm tra
     * @return true nếu hợp lệ; ngược lại false
     */
    public static boolean laSoDienThoaiHopLe(String soDienThoai) {
        if (laChuoiRong(soDienThoai)) {
            return false;
        }
        return PATTERN_SO_DIEN_THOAI.matcher(soDienThoai.trim()).matches();
    }

    /**
     * Kiểm tra giá trị điểm số có nằm trong khoảng hợp lệ [0, 10] hay không.
     *
     * @param diem giá trị điểm kiểu double
     * @return true nếu 0 <= diem <= 10 và không phải NaN/Infinity; ngược lại false
     */
    public static boolean laDiemHopLe(double diem) {
        return !Double.isNaN(diem) && !Double.isInfinite(diem) && diem >= 0.0 && diem <= 10.0;
    }

    /**
     * Hàm nạp chồng (overload) kiểm tra điểm nhập dưới dạng chuỗi từ ô JTextField.
     * Chấp nhận cả dấu chấm '.' và dấu phẩy ',' (tự đổi sang '.').
     *
     * @param diemStr chuỗi điểm người dùng nhập
     * @return true nếu chuyển được sang double và nằm trong [0, 10]; ngược lại false
     */
    public static boolean laDiemHopLe(String diemStr) {
        if (laChuoiRong(diemStr)) {
            return false;
        }
        try {
            double diem = Double.parseDouble(diemStr.trim().replace(',', '.'));
            return laDiemHopLe(diem);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Kiểm tra mã sinh viên / mã môn học hợp lệ (chữ không dấu, số, '_', '-', độ dài 2-20).
     *
     * @param ma chuỗi mã cần kiểm tra
     * @return true nếu hợp lệ; ngược lại false
     */
    public static boolean laMaHopLe(String ma) {
        if (laChuoiRong(ma)) {
            return false;
        }
        return PATTERN_MA.matcher(ma.trim()).matches();
    }

    /**
     * Kiểm tra chuỗi có phải số nguyên dương (> 0) hay không (tiện ích cho Long khi kiểm tra số tín chỉ).
     *
     * @param s chuỗi cần kiểm tra
     * @return true nếu là số nguyên dương; ngược lại false
     */
    public static boolean laSoNguyenDuong(String s) {
        if (laChuoiRong(s)) {
            return false;
        }
        try {
            return Integer.parseInt(s.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Chuyển chuỗi ngày (hỗ trợ dd/MM/yyyy hoặc yyyy-MM-dd) sang LocalDate.
     *
     * @param ngayStr chuỗi ngày cần chuyển
     * @return đối tượng LocalDate nếu hợp lệ, hoặc null nếu sai định dạng / ngày không tồn tại
     */
    public static LocalDate chuyenChuoiThanhNgay(String ngayStr) {
        if (laChuoiRong(ngayStr)) {
            return null;
        }
        String trimmed = ngayStr.trim();
        try {
            if (trimmed.contains("/")) {
                return LocalDate.parse(trimmed, DINH_DANG_VN);
            }
            if (trimmed.contains("-")) {
                return LocalDate.parse(trimmed, DINH_DANG_ISO);
            }
            return null;
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    /**
     * Kiểm tra chuỗi ngày có đúng định dạng và tồn tại trên lịch hay không.
     *
     * @param ngayStr chuỗi ngày (dd/MM/yyyy hoặc yyyy-MM-dd)
     * @return true nếu hợp lệ; ngược lại false
     */
    public static boolean laNgayHopLe(String ngayStr) {
        return chuyenChuoiThanhNgay(ngayStr) != null;
    }

    /**
     * Kiểm tra ngày sinh hợp lệ: đúng định dạng, từ năm 1900 trở lại đây và không lớn hơn ngày hiện tại.
     *
     * @param ngayStr chuỗi ngày sinh (dd/MM/yyyy hoặc yyyy-MM-dd)
     * @return true nếu là ngày sinh hợp lệ; ngược lại false
     */
    public static boolean laNgaySinhHopLe(String ngayStr) {
        LocalDate date = chuyenChuoiThanhNgay(ngayStr);
        if (date == null) {
            return false;
        }
        LocalDate homNay = LocalDate.now();
        return !date.isAfter(homNay) && date.getYear() >= 1900;
    }

    /**
     * Định dạng LocalDate sang chuỗi chuẩn Việt Nam (dd/MM/yyyy).
     *
     * @param date ngày cần định dạng
     * @return chuỗi dd/MM/yyyy hoặc chuỗi rỗng nếu date == null
     */
    public static String dinhDangNgay(LocalDate date) {
        return (date != null) ? date.format(DINH_DANG_HIEN_THI) : "";
    }
}
