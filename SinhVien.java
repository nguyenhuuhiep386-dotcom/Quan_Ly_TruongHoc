package Quan_Ly_TruongHoc;

import java.util.Date;

public class SinhVien extends Nguoi {

    private String maSV;
    private Date ngayVaoTruong;
    private String chuyenNganh;
    private double diemTB;

    public SinhVien() {}

    public SinhVien(String maSO, String hoTen, Date ngaySinh, String gioiTinh,
                     String diaChi, String email, String sdt,
                     String maSV, Date ngayVaoTruong, String chuyenNganh, double diemTB) {
        super(maSO, hoTen, ngaySinh, gioiTinh, diaChi, email, sdt);
        this.maSV = maSV;
        this.ngayVaoTruong = ngayVaoTruong;
        this.chuyenNganh = chuyenNganh;
        this.diemTB = diemTB;
    }

    public void dangKyHocPhan(LopHocPhan lhp) {
        if (lhp != null) {
            lhp.themSinhVien(this);
        }
    }

    public void xemLichHoc() {
        // logic xem lịch học
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Sinh viên: " + hoTen + " - " + maSV + " - Ngày sinh: " + ngaySinh + " - Chuyên ngành: " + chuyenNganh);
    }

    // Getter/Setter
    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }

    public Date getNgayVaoTruong() { return ngayVaoTruong; }
    public void setNgayVaoTruong(Date ngayVaoTruong) { this.ngayVaoTruong = ngayVaoTruong; }

    public String getChuyenNganh() { return chuyenNganh; }
    public void setChuyenNganh(String chuyenNganh) { this.chuyenNganh = chuyenNganh; }

    public double getDiemTB() { return diemTB; }
    public void setDiemTB(double diemTB) { this.diemTB = diemTB; }
}
