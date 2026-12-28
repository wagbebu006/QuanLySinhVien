package qlsv.model;

/**
 * Lớp trừu tượng (abstract class) biểu diễn các thông tin chung của một con người.
 *
 * Lưu ý khi vấn đáp OOP:
 * - Không thể tạo đối tượng trực tiếp bằng `new Nguoi()` vì đây là lớp trừu tượng.
 * - Dùng làm lớp cha để lớp `SinhVien` (do Hưng viết) kế thừa (`extends Nguoi`),
 *   tránh lặp code và thể hiện tính Trừu tượng (Abstraction) + Kế thừa (Inheritance) + Đa hình (Polymorphism).
 */
public abstract class Nguoi {

    // Dùng protected để các lớp con (như SinhVien) có thể truy cập trực tiếp nếu cần
    protected String hoTen;
    protected String email;

    public Nguoi() {
    }

    public Nguoi(String hoTen, String email) {
        this.hoTen = hoTen;
        this.email = email;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Phương thức trừu tượng: chỉ khai báo tên hàm, không có phần thân.
     * Mọi lớp con kế thừa Nguoi (ví dụ SinhVien) BẮT BUỘC phải ghi đè (@Override)
     * để định nghĩa cách hiển thị thông tin tóm tắt của riêng mình.
     *
     * @return chuỗi thông tin tóm tắt của đối tượng
     */
    public abstract String layThongTinTomTat();
}
