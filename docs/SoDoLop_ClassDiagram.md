# Sơ đồ lớp (Class Diagram) — Hệ thống Quản lý Sinh viên và Điểm (UTT)

Tài liệu này hỗ trợ **Hưng** đưa vào báo cáo môn học và chuẩn bị vấn đáp (OOP + JDBC + Swing).

## 1. Sơ đồ lớp Mermaid

```mermaid
classDiagram
    direction TB

    class Nguoi {
        <<abstract>>
        #String hoTen
        #String email
        +Nguoi()
        +Nguoi(hoTen: String, email: String)
        +getHoTen() String
        +setHoTen(hoTen: String) void
        +getEmail() String
        +setEmail(email: String) void
        +layThongTinTomTat()* String
    }

    class SinhVien {
        +String GIOI_TINH_NAM = "Nam"
        +String GIOI_TINH_NU = "Nữ"
        +String GIOI_TINH_KHAC = "Khác"
        -String maSV
        -LocalDate ngaySinh
        -String gioiTinh
        -String lop
        -String soDienThoai
        +SinhVien()
        +SinhVien(maSV, hoTen, ngaySinh, gioiTinh, lop, email, soDienThoai)
        +getMaSV() String
        +setMaSV(maSV: String) void
        +getNgaySinh() LocalDate
        +setNgaySinh(ngaySinh: LocalDate) void
        +getGioiTinh() String
        +setGioiTinh(gioiTinh: String) void
        +getLop() String
        +setLop(lop: String) void
        +getSoDienThoai() String
        +setSoDienThoai(soDienThoai: String) void
        +getNgaySinhFormatted() String
        +layThongTinTomTat() String
        +toString() String
        +equals(obj: Object) boolean
        +hashCode() int
    }

    class TaiKhoan {
        +String VAI_TRO_ADMIN = "ADMIN"
        +String VAI_TRO_GIANG_VIEN = "GIANGVIEN"
        -String tenDangNhap
        -String matKhau
        -String hoTen
        -String vaiTro
        +laAdmin() boolean
        +toString() String
    }

    class Validator {
        <<utility>>
        +laChuoiRong(s: String)$ boolean
        +laEmailHopLe(email: String)$ boolean
        +laSoDienThoaiHopLe(soDienThoai: String)$ boolean
        +laDiemHopLe(diem: double)$ boolean
        +laDiemHopLe(diemStr: String)$ boolean
        +laMaHopLe(ma: String)$ boolean
        +laSoNguyenDuong(s: String)$ boolean
        +chuyenChuoiThanhNgay(ngayStr: String)$ LocalDate
        +laNgayHopLe(ngayStr: String)$ boolean
        +laNgaySinhHopLe(ngayStr: String)$ boolean
        +dinhDangNgay(date: LocalDate)$ String
    }

    class DBConnection {
        <<utility>>
        -String URL
        -String USER
        -String PASSWORD
        +getConnection()$ Connection
    }

    class UITheme {
        <<utility>>
        +Color NAVY_PRIMARY
        +Color ORANGE_ACCENT
        +loadIcon(path: String, w: int, h: int)$ ImageIcon
        +applyWindowIcon(frame: JFrame)$ void
        +styleButton(btn, bg, hover, fg)$ void
    }

    class SinhVienDAO {
        -String thongBaoLoiGanNhat
        +getThongBaoLoiGanNhat() String
        +layTatCa() List~SinhVien~
        +them(sv: SinhVien) boolean
        +sua(sv: SinhVien) boolean
        +xoa(maSV: String) boolean
        +timTheoMa(maSV: String) SinhVien
        +timKiem(tuKhoa: String) List~SinhVien~
        +sapXep(tieuChi: String) List~SinhVien~
        +timKiemVaSapXep(tuKhoa: String, tieuChi: String) List~SinhVien~
        +kiemTraTrungMa(maSV: String) boolean
        +kiemTraTrungEmail(email: String, maSVLoaiTru: String) boolean
        +layDanhSachLop() List~String~
        -anhXaResultSet(rs: ResultSet) SinhVien
        -chuyenTieuChiThanhOrderBy(tieuChi: String) String
    }

    class TaiKhoanDAO {
        +kiemTraDangNhap(tenDangNhap: String, matKhau: String) TaiKhoan
    }

    class PanelQuanLySinhVien {
        -SinhVienDAO sinhVienDAO
        -DefaultTableModel tableModel
        -boolean dangChonSua
        -String maSVDangChon
        +PanelQuanLySinhVien()
        +taiLaiDanhSach() void
        +hienThiDanhSach(danhSach: List~SinhVien~) void
        -xuLyThem() void
        -xuLySua() void
        -xuLyXoa() void
        -lamMoiForm() void
        -docVaKiemTraDuLieuForm(laThemMoi: boolean) SinhVien
    }

    class FormDangNhap {
        -TaiKhoanDAO taiKhoanDAO
        -xuLyDangNhap() void
        -xuLyThoat() void
    }

    class FormTrangChu {
        -TaiKhoan taiKhoanDangNhap
        -JTabbedPane tabbedPane
        -phanQuyenGiaoDien() void
    }

    class Main {
        +main(args: String[])$ void
    }

    Nguoi <|-- SinhVien : extends
    SinhVienDAO ..> DBConnection : uses
    SinhVienDAO ..> SinhVien : CRUD / maps
    SinhVienDAO ..> Validator : validates
    TaiKhoanDAO ..> DBConnection : uses
    TaiKhoanDAO ..> TaiKhoan : maps
    PanelQuanLySinhVien *-- SinhVienDAO : uses
    PanelQuanLySinhVien ..> SinhVien : creates/displays
    PanelQuanLySinhVien ..> Validator : validates input
    PanelQuanLySinhVien ..> UITheme : styles UI + logo
    FormDangNhap *-- TaiKhoanDAO : uses
    FormDangNhap ..> Validator : checks empty
    FormDangNhap ..> UITheme : styles UI + logo
    FormDangNhap ..> FormTrangChu : opens
    FormTrangChu o-- TaiKhoan : stores session
    FormTrangChu *-- PanelQuanLySinhVien : tab 1 (ADMIN)
    FormTrangChu ..> UITheme : styles UI + logo
    Main ..> FormDangNhap : launches
```

## 2. Giải thích mối quan hệ giữa các lớp (dùng khi vấn đáp)

| Mối quan hệ | Ký hiệu UML | Ý nghĩa trong code |
| --- | --- | --- |
| `SinhVien` kế thừa `Nguoi` | Generalization (`<\|--`) | `public class SinhVien extends Nguoi`, tái sử dụng `hoTen`, `email` và ghi đè phương thức trừu tượng `layThongTinTomTat()`. |
| `PanelQuanLySinhVien` sử dụng `SinhVienDAO` | Composition (`*--`) | Tách riêng tầng giao diện (`ui`) và tầng truy vấn CSDL (`dao`). |
| `SinhVienDAO` dùng `DBConnection` & `Validator` | Dependency (`..>`) | Gọi các hàm `static` để mở kết nối JDBC và kiểm tra chuỗi rỗng trước khi truy vấn. |
| `FormTrangChu` chứa `PanelQuanLySinhVien` | Composition (`*--`) | Hiển thị Tab **Quản lý Sinh viên** chỉ khi tài khoản đăng nhập có vai trò `ADMIN`. |

## 3. Thể hiện 4 tính chất OOP & Kỹ thuật JDBC / Swing

- **Trừu tượng (Abstraction):** `Nguoi` là `abstract class` với phương thức `layThongTinTomTat()`.
- **Kế thừa (Inheritance):** `SinhVien extends Nguoi`, gọi `super(hoTen, email)`.
- **Đa hình (Polymorphism):** `SinhVien` ghi đè `@Override layThongTinTomTat()` và `toString()` (phục vụ hiển thị trong `JComboBox<SinhVien>`).
- **Đóng gói (Encapsulation):** Toàn bộ thuộc tính `private` kèm getter/setter; `Validator` có constructor `private`.
- **Chống SQL Injection:** `SinhVienDAO` sử dụng `PreparedStatement` với tham số `?` và danh sách trắng (`switch`) cho `ORDER BY`.
- **Quản lý tài nguyên:** Dùng `try-with-resources` để tự động đóng `Connection`, `PreparedStatement`, `ResultSet`.
- **Kiểm tra dữ liệu đầu vào:** `Validator` bắt rỗng, email, số điện thoại 10 số bắt đầu bằng 0, ngày sinh thực tế (`ResolverStyle.STRICT`), điểm `[0, 10]`.
- **Xử lý trùng lặp:** Bắt trùng `ma_sv` và `email` trước khi ghi xuống MySQL; luôn hỏi `JOptionPane.showConfirmDialog` trước khi xóa.

## 4. Hướng dẫn phối hợp cho các thành viên khác

- **Quỳnh (Quản lý Điểm):**
  - Lấy danh sách sinh viên cho ComboBox: `List<SinhVien> ds = new SinhVienDAO().layTatCa();`
  - `SinhVien.toString()` trả về dạng `SV001 - Nguyễn Văn An (CNTT01)` để hiển thị đẹp ngay trên `JComboBox<SinhVien>`.
  - Kiểm tra điểm nhập: `Validator.laDiemHopLe(double)` hoặc `Validator.laDiemHopLe(String)`.
- **Long (Quản lý Môn học):**
  - Kiểm tra chuỗi rỗng: `Validator.laChuoiRong(s)`.
  - Kiểm tra mã môn: `Validator.laMaHopLe(ma)`.
  - Kiểm tra số tín chỉ: `Validator.laSoNguyenDuong(s)`.
