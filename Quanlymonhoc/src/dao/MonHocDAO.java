/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.MonHoc;
import util.DBConnection;   // sửa theo package DBConnection của Hiệp
/**
 *
 * @author ASUS
 */
public class MonHocDAO {
     private static final String SELECT =
            "SELECT ma_mh, ten_mh, so_tin_chi, he_so_qua_trinh, he_so_cuoi_ky FROM mon_hoc";

    public List<MonHoc> layTatCa() throws SQLException {
        return truyVan(SELECT + " ORDER BY ma_mh");
    }

    public MonHoc timTheoMa(String maMH) throws SQLException {
        List<MonHoc> ds = truyVan(SELECT + " WHERE ma_mh = ?", maMH);
        return ds.isEmpty() ? null : ds.get(0);
    }

    public List<MonHoc> timKiem(String tuKhoa) throws SQLException {
        // vô hiệu hóa ký tự đại diện của LIKE do người dùng gõ vào
        String k = "%" + tuKhoa.trim().replace("!", "!!").replace("%", "!%")
                .replace("_", "!_").replace("[", "![") + "%";
        return truyVan(SELECT + " WHERE ma_mh LIKE ? ESCAPE '!' OR ten_mh LIKE ? ESCAPE '!'"
                + " ORDER BY ma_mh", k, k);
    }

    public List<MonHoc> sapXep(String tieuChi) throws SQLException {
        // chỉ nhận các giá trị cố định, tránh SQL injection ở ORDER BY
        String orderBy;
        switch (tieuChi) {
            case "TEN_ASC":       orderBy = "ten_mh ASC"; break;
            case "TEN_DESC":      orderBy = "ten_mh DESC"; break;
            case "TIN_CHI_ASC":   orderBy = "so_tin_chi ASC, ma_mh"; break;
            case "TIN_CHI_DESC":  orderBy = "so_tin_chi DESC, ma_mh"; break;
            default:              orderBy = "ma_mh";
        }
        return truyVan(SELECT + " ORDER BY " + orderBy);
    }

    public boolean them(MonHoc mh) throws SQLException {
        return capNhat("INSERT INTO mon_hoc(ma_mh, ten_mh, so_tin_chi, he_so_qua_trinh, he_so_cuoi_ky)"
                + " VALUES (?, ?, ?, ?, ?)",
                mh.getMaMH(), mh.getTenMH(), mh.getSoTinChi(),
                mh.getHeSoQuaTrinh(), mh.getHeSoCuoiKy());
    }

    public boolean sua(MonHoc mh) throws SQLException {
        return capNhat("UPDATE mon_hoc SET ten_mh = ?, so_tin_chi = ?, he_so_qua_trinh = ?,"
                + " he_so_cuoi_ky = ? WHERE ma_mh = ?",
                mh.getTenMH(), mh.getSoTinChi(), mh.getHeSoQuaTrinh(),
                mh.getHeSoCuoiKy(), mh.getMaMH());
    }

    /** Ném SQLException (SQLState "23...") nếu môn học đã có điểm. */
    public boolean xoa(String maMH) throws SQLException {
        return capNhat("DELETE FROM mon_hoc WHERE ma_mh = ?", maMH);
    }

    private boolean capNhat(String sql, Object... thamSo) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < thamSo.length; i++) ps.setObject(i + 1, thamSo[i]);
            return ps.executeUpdate() > 0;
        }
    }

    private List<MonHoc> truyVan(String sql, Object... thamSo) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < thamSo.length; i++) ps.setObject(i + 1, thamSo[i]);
            try (ResultSet rs = ps.executeQuery()) {
                List<MonHoc> ds = new ArrayList<>();
                while (rs.next()) {
                    ds.add(new MonHoc(rs.getString("ma_mh"), rs.getString("ten_mh"),
                            rs.getInt("so_tin_chi"), rs.getDouble("he_so_qua_trinh"),
                            rs.getDouble("he_so_cuoi_ky")));
                }
                return ds;
            }
        }
    
}
}
