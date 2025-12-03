package Quan_Ly_TruongHoc;

import java.util.Date;

public abstract class Nguoi {
    protected String maSO;
    protected String hoTen;
    protected Date ngaySinh;
    protected String gioiTinh;
    protected String diaChi;
    protected String email;
    protected String sdt;

    public Nguoi() {}

    public Nguoi(String maSO, String hoTen, Date ngaySinh, String gioiTinh,
                 String diaChi, String email, String sdt) {
        this.maSO = maSO;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.diaChi = diaChi;
        this.email = email;
        this.sdt = sdt;
    }
    public String getMaSO() { return maSO; }
    public void setMaSO(String maSO) { this.maSO = maSO; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public Date getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(Date ngaySinh) { this.ngaySinh = ngaySinh; }

    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSdt() { return sdt; }
    public void setSdt(String sdt) { this.sdt = sdt; }

    public abstract void hienThiThongTin();
}
