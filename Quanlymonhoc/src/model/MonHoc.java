/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */
public class MonHoc {
    private String maMH;
    private String tenMH;
    private int soTinChi;
    private double heSoQuaTrinh = 0.4;
    private double heSoCuoiKy = 0.6;

    public MonHoc() { }

    public MonHoc(String maMH, String tenMH, int soTinChi) {
        this.maMH = maMH;
        this.tenMH = tenMH;
        this.soTinChi = soTinChi;
    }

    public MonHoc(String maMH, String tenMH, int soTinChi, double heSoQuaTrinh, double heSoCuoiKy) {
        this(maMH, tenMH, soTinChi);
        this.heSoQuaTrinh = heSoQuaTrinh;
        this.heSoCuoiKy = heSoCuoiKy;
    }

    public String getMaMH() { return maMH; }
    public void setMaMH(String maMH) { this.maMH = maMH; }
    public String getTenMH() { return tenMH; }
    public void setTenMH(String tenMH) { this.tenMH = tenMH; }
    public int getSoTinChi() { return soTinChi; }
    public void setSoTinChi(int soTinChi) { this.soTinChi = soTinChi; }
    public double getHeSoQuaTrinh() { return heSoQuaTrinh; }
    public void setHeSoQuaTrinh(double heSo) { this.heSoQuaTrinh = heSo; }
    public double getHeSoCuoiKy() { return heSoCuoiKy; }
    public void setHeSoCuoiKy(double heSo) { this.heSoCuoiKy = heSo; }

    @Override
    public String toString() { return maMH + " - " + tenMH; }
}
