-- ============================================================
-- CƠ SỞ DỮ LIỆU: QUẢN LÝ SINH VIÊN VÀ ĐIỂM
-- Nhóm: Hiệp (Trưởng nhóm), Hưng, Long, Quỳnh, Phi Dương
-- Hệ quản trị CSDL: MySQL 8.0+ (UTF-8 tiếng Việt: utf8mb4)
-- ============================================================

DROP DATABASE IF EXISTS quan_ly_sinh_vien;
CREATE DATABASE quan_ly_sinh_vien
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE quan_ly_sinh_vien;

-- ------------------------------------------------------------
-- 1. Bảng tai_khoan (Hiệp phụ trách đăng nhập & phân quyền)
-- ------------------------------------------------------------
CREATE TABLE tai_khoan (
    ten_dang_nhap VARCHAR(50) PRIMARY KEY,
    mat_khau      VARCHAR(100) NOT NULL,
    ho_ten        VARCHAR(100) NOT NULL,
    vai_tro       ENUM('ADMIN', 'GIANGVIEN') NOT NULL DEFAULT 'GIANGVIEN'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ------------------------------------------------------------
-- 2. Bảng sinh_vien (Hưng phụ trách)
-- ------------------------------------------------------------
CREATE TABLE sinh_vien (
    ma_sv         VARCHAR(20) PRIMARY KEY,
    ho_ten        VARCHAR(100) NOT NULL,
    ngay_sinh     DATE NOT NULL,
    gioi_tinh     ENUM('Nam', 'Nữ', 'Khác') NOT NULL DEFAULT 'Nam',
    lop           VARCHAR(30) NOT NULL,
    email         VARCHAR(100) UNIQUE,
    so_dien_thoai VARCHAR(15)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ------------------------------------------------------------
-- 3. Bảng mon_hoc (Long phụ trách)
-- ------------------------------------------------------------
CREATE TABLE mon_hoc (
    ma_mh           VARCHAR(20) PRIMARY KEY,
    ten_mh          VARCHAR(100) NOT NULL,
    so_tin_chi      INT NOT NULL,
    he_so_qua_trinh DOUBLE NOT NULL DEFAULT 0.3,
    he_so_cuoi_ky   DOUBLE NOT NULL DEFAULT 0.7,
    CONSTRAINT chk_so_tin_chi CHECK (so_tin_chi > 0 AND so_tin_chi <= 10),
    CONSTRAINT chk_he_so_qt CHECK (he_so_qua_trinh >= 0 AND he_so_qua_trinh <= 1),
    CONSTRAINT chk_he_so_ck CHECK (he_so_cuoi_ky >= 0 AND he_so_cuoi_ky <= 1),
    CONSTRAINT chk_tong_he_so CHECK (ROUND(he_so_qua_trinh + he_so_cuoi_ky, 2) = 1.00)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ------------------------------------------------------------
-- 4. Bảng bang_diem (Quỳnh phụ trách nhập điểm, Dương thống kê)
--    Khóa chính kép (ma_sv, ma_mh): mỗi SV chỉ có 1 dòng điểm cho 1 môn
-- ------------------------------------------------------------
CREATE TABLE bang_diem (
    ma_sv          VARCHAR(20) NOT NULL,
    ma_mh          VARCHAR(20) NOT NULL,
    diem_qua_trinh DOUBLE NOT NULL DEFAULT 0,
    diem_cuoi_ky   DOUBLE NOT NULL DEFAULT 0,
    PRIMARY KEY (ma_sv, ma_mh),
    CONSTRAINT fk_diem_sinhvien FOREIGN KEY (ma_sv)
        REFERENCES sinh_vien(ma_sv)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT fk_diem_monhoc FOREIGN KEY (ma_mh)
        REFERENCES mon_hoc(ma_mh)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT chk_diem_qt CHECK (diem_qua_trinh >= 0 AND diem_qua_trinh <= 10),
    CONSTRAINT chk_diem_ck CHECK (diem_cuoi_ky >= 0 AND diem_cuoi_ky <= 10)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- DỮ LIỆU MẪU ĐỂ CẢ NHÓM TEST NGAY
-- ============================================================

-- Tài khoản mẫu (Mật khẩu lưu dạng plain-text cho bài tập cơ bản)
INSERT INTO tai_khoan (ten_dang_nhap, mat_khau, ho_ten, vai_tro) VALUES
('admin', '123456', 'Nguyễn Văn Hiệp', 'ADMIN'),
('gv01',  '123456', 'Trần Thị Lan',    'GIANGVIEN'),
('gv02',  '123456', 'Lê Minh Tuấn',    'GIANGVIEN');

-- 5 Sinh viên mẫu
INSERT INTO sinh_vien (ma_sv, ho_ten, ngay_sinh, gioi_tinh, lop, email, so_dien_thoai) VALUES
('SV001', 'Nguyễn Văn An',    '2005-03-15', 'Nam', 'CNTT01', 'an.nv@sv.edu.vn',    '0901234561'),
('SV002', 'Trần Thị Bích',    '2005-07-22', 'Nữ',  'CNTT01', 'bich.tt@sv.edu.vn',  '0901234562'),
('SV003', 'Lê Hoàng Cường',   '2005-11-05', 'Nam', 'CNTT02', 'cuong.lh@sv.edu.vn', '0901234563'),
('SV004', 'Phạm Minh Dung',   '2005-01-30', 'Nữ',  'CNTT02', 'dung.pm@sv.edu.vn',  '0901234564'),
('SV005', 'Hoàng Đức Em',     '2005-09-12', 'Nam', 'CNTT01', 'em.hd@sv.edu.vn',    '0901234565');

-- 4 Môn học mẫu
INSERT INTO mon_hoc (ma_mh, ten_mh, so_tin_chi, he_so_qua_trinh, he_so_cuoi_ky) VALUES
('JAVA01', 'Lập trình Java',                3, 0.3, 0.7),
('CSDL01', 'Cơ sở dữ liệu',                 3, 0.3, 0.7),
('CTDL01', 'Cấu trúc dữ liệu & Giải thuật', 4, 0.4, 0.6),
('MMT01',  'Mạng máy tính',                 3, 0.3, 0.7);

-- Dữ liệu điểm mẫu
INSERT INTO bang_diem (ma_sv, ma_mh, diem_qua_trinh, diem_cuoi_ky) VALUES
('SV001', 'JAVA01', 8.5, 9.0),
('SV001', 'CSDL01', 7.5, 8.0),
('SV002', 'JAVA01', 9.0, 8.5),
('SV002', 'CTDL01', 8.0, 7.5),
('SV003', 'JAVA01', 6.5, 7.0),
('SV003', 'MMT01',  7.0, 6.5),
('SV004', 'CSDL01', 8.0, 9.0),
('SV005', 'JAVA01', 5.0, 4.5);
