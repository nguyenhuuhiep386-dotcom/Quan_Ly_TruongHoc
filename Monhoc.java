package Quan_Ly_TruongHoc;

public class Monhoc {

    private String maMH;
    private String tenMH;
    private int soTinChi;

    public Monhoc() {}

    public Monhoc(String maMH, String tenMH, int soTinChi) {
        this.maMH = maMH;
        this.tenMH = tenMH;
        this.soTinChi = soTinChi;
    }

    public void hienThiThongTin() {
        System.out.println("Môn học: " + tenMH + " - " + soTinChi + " tín chỉ");
    }

    public String getMaMH() { return maMH; }
    public void setMaMH(String maMH) { this.maMH = maMH; }

    public String getTenMH() { return tenMH; }
    public void setTenMH(String tenMH) { this.tenMH = tenMH; }

    public int getSoTinChi() { return soTinChi; }
    public void setSoTinChi(int soTinChi) { this.soTinChi = soTinChi; }
}
