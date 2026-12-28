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
            "SELECT maMH, tenMH, soTinChi, heSoQuaTrinh, heSoCuoiKy FROM MonHoc";

    public List<MonHoc> layTatCa() throws SQLException {
        return truyVan(SELECT + " ORDER BY maMH");
    }

    public MonHoc timTheoMa(String maMH) throws SQLException {
        List<MonHoc> ds = truyVan(SELECT + " WHERE maMH = ?", maMH);
        return ds.isEmpty() ? null : ds.get(0);
    }

    public List<MonHoc> timKiem(String tuKhoa) throws SQLException {
        // vô hiệu hóa ký tự đại diện của LIKE do người dùng gõ vào
        String k = "%" + tuKhoa.trim().replace("!", "!!").replace("%", "!%")
                .replace("_", "!_").replace("[", "![") + "%";
        return truyVan(SELECT + " WHERE maMH LIKE ? ESCAPE '!' OR tenMH LIKE ? ESCAPE '!'"
                + " ORDER BY maMH", k, k);
    }

    public List<MonHoc> sapXep(String tieuChi) throws SQLException {
        // chỉ nhận các giá trị cố định, tránh SQL injection ở ORDER BY
        String orderBy;
        switch (tieuChi) {
            case "TEN_ASC":       orderBy = "tenMH ASC"; break;
            case "TEN_DESC":      orderBy = "tenMH DESC"; break;
            case "TIN_CHI_ASC":   orderBy = "soTinChi ASC, maMH"; break;
            case "TIN_CHI_DESC":  orderBy = "soTinChi DESC, maMH"; break;
            default:              orderBy = "maMH";
        }
        return truyVan(SELECT + " ORDER BY " + orderBy);
    }

    public boolean them(MonHoc mh) throws SQLException {
        return capNhat("INSERT INTO MonHoc(maMH, tenMH, soTinChi, heSoQuaTrinh, heSoCuoiKy)"
                + " VALUES (?, ?, ?, ?, ?)",
                mh.getMaMH(), mh.getTenMH(), mh.getSoTinChi(),
                mh.getHeSoQuaTrinh(), mh.getHeSoCuoiKy());
    }

    public boolean sua(MonHoc mh) throws SQLException {
        return capNhat("UPDATE MonHoc SET tenMH = ?, soTinChi = ?, heSoQuaTrinh = ?,"
                + " heSoCuoiKy = ? WHERE maMH = ?",
                mh.getTenMH(), mh.getSoTinChi(), mh.getHeSoQuaTrinh(),
                mh.getHeSoCuoiKy(), mh.getMaMH());
    }

    /** Ném SQLException (SQLState "23...") nếu môn học đã có điểm. */
    public boolean xoa(String maMH) throws SQLException {
        return capNhat("DELETE FROM MonHoc WHERE maMH = ?", maMH);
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
                    ds.add(new MonHoc(rs.getString("maMH"), rs.getString("tenMH"),
                            rs.getInt("soTinChi"), rs.getDouble("heSoQuaTrinh"),
                            rs.getDouble("heSoCuoiKy")));
                }
                return ds;
            }
        }
    
}
}
