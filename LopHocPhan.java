package Quan_Ly_TruongHoc;

import java.util.ArrayList;

public class LopHocPhan {

    private String maLHP;
    private int hocKy;
    private int soLuong;
    private String phongHoc;
    private ArrayList<SinhVien> danhSachSV = new ArrayList<>();

    public LopHocPhan() {}

    public LopHocPhan(String maLHP, int hocKy, int soLuong, String phongHoc) {
        this.maLHP = maLHP;
        this.hocKy = hocKy;
        this.soLuong = soLuong;
        this.phongHoc = phongHoc;
    }

    public void themSinhVien(SinhVien sv) {
        if (sv != null) danhSachSV.add(sv);
    }

    public void xoaSinhVien(String maSV) {
        danhSachSV.removeIf(sv -> sv.getMaSV().equals(maSV));
    }

    public void xemDanhSachSV() {
        if (danhSachSV.isEmpty()) System.out.println("Danh sách sinh viên trống!");
        else danhSachSV.forEach(SinhVien::hienThiThongTin);
    }

    // Getter/Setter
    public String getMaLHP() { return maLHP; }
    public void setMaLHP(String maLHP) { this.maLHP = maLHP; }

    public int getHocKy() { return hocKy; }
    public void setHocKy(int hocKy) { this.hocKy = hocKy; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public String getPhongHoc() { return phongHoc; }
    public void setPhongHoc(String phongHoc) { this.phongHoc = phongHoc; }

    public ArrayList<SinhVien> getDanhSachSV() { return danhSachSV; }
}
