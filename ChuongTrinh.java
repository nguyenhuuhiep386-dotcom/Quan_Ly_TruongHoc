package Quan_Ly_TruongHoc;

public class ChuongTrinh {
    private String maCT;
    private String tenCT;
    private String bacHoc;
    private int soTinChi;

    public ChuongTrinh(String maCT, String tenCT, String bacHoc, int soTinChi) {
        this.maCT = maCT;
        this.tenCT = tenCT;
        this.bacHoc = bacHoc;
        this.soTinChi = soTinChi;
    }

    public void hienThiThongTin() {
        System.out.println("CT: " + maCT + " - " + tenCT + " - " + bacHoc + " - " + soTinChi + " TC");
    }
}