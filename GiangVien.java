package Quan_Ly_TruongHoc;

import java.util.Date;

public class GiangVien extends Nguoi {

    private String maGV;
    private String trinhDo;
    private String chuyenNganh;
    private String phongBan;

    public GiangVien() { super(); }

    public GiangVien(String maSO, String hoTen, Date ngaySinh, String gioiTinh,
                     String diaChi, String email, String sdt,
                     String maGV, String trinhDo, String chuyenNganh, String phongBan) {
        super(maSO, hoTen, ngaySinh, gioiTinh, diaChi, email, sdt);
        this.maGV = maGV;
        this.trinhDo = trinhDo;
        this.chuyenNganh = chuyenNganh;
        this.phongBan = phongBan;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Giảng viên: " + hoTen + " - " + maGV + " - " + trinhDo + " - " + chuyenNganh + " - " + phongBan);
    }

    // Getter/Setter
    public String getMaGV() { return maGV; }
    public void setMaGV(String maGV) { this.maGV = maGV; }

    public String getTrinhDo() { return trinhDo; }
    public void setTrinhDo(String trinhDo) { this.trinhDo = trinhDo; }

    public String getChuyenNganh() { return chuyenNganh; }
    public void setChuyenNganh(String chuyenNganh) { this.chuyenNganh = chuyenNganh; }

    public String getPhongBan() { return phongBan; }
    public void setPhongBan(String phongBan) { this.phongBan = phongBan; }
}
