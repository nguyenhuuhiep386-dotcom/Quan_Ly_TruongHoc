package Quan_Ly_TruongHoc;

import java.util.Date;

public class DangKyHocPhan {

    private String maDK;
    private Date ngayDK;
    private String trangThai;

    public DangKyHocPhan() {}

    public DangKyHocPhan(String maDK, Date ngayDK, String trangThai) {
        this.maDK = maDK;
        this.ngayDK = ngayDK;
        this.trangThai = trangThai;
    }

    // Getter/Setter
    public String getMaDK() { return maDK; }
    public void setMaDK(String maDK) { this.maDK = maDK; }

    public Date getNgayDK() { return ngayDK; }
    public void setNgayDK(Date ngayDK) { this.ngayDK = ngayDK; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
}
