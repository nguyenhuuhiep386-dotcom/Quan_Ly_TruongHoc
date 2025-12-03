package Quan_Ly_TruongHoc;

import java.util.Date;

public class Quantri extends Nguoi {

    private String maQT;
    private String chucVu;

    public Quantri() {}

    public Quantri(String maSO, String hoTen, Date ngaySinh, String gioiTinh,
                   String diaChi, String email, String sdt, String maQT, String chucVu) {
        super(maSO, hoTen, ngaySinh, gioiTinh, diaChi, email, sdt);
        this.maQT = maQT;
        this.chucVu = chucVu;
    }

    public void themThongBao() {}
    public void xemThongBao() {}

    @Override
    public void hienThiThongTin() {
        System.out.println("Quản trị: " + hoTen + " - " + maQT + " - " + chucVu);
    }

    // Getter/Setter
    public String getMaQT() { return maQT; }
    public void setMaQT(String maQT) { this.maQT = maQT; }

    public String getChucVu() { return chucVu; }
    public void setChucVu(String chucVu) { this.chucVu = chucVu; }
}
