package Quan_Ly_TruongHoc;

import java.util.ArrayList;

public class QuanLyMonhoc implements IQuanLy<Monhoc> {

    private ArrayList<Monhoc> danhSachMonHoc = new ArrayList<>();

    @Override
    public void them(Monhoc obj) {
        if (obj != null) danhSachMonHoc.add(obj);
    }

    @Override
    public void capNhat(Monhoc obj) {
        for (int i = 0; i < danhSachMonHoc.size(); i++) {
            if (danhSachMonHoc.get(i).getMaMH().equals(obj.getMaMH())) {
                danhSachMonHoc.set(i, obj);
                System.out.println("Cập nhật thành công môn học: " + obj.getMaMH());
                return;
            }
        }
        System.out.println("Không tìm thấy môn học để cập nhật!");
    }

    @Override
    public void xoa(String maMH) {
        boolean removed = danhSachMonHoc.removeIf(m -> m.getMaMH().equals(maMH));
        if (removed) System.out.println("Đã xóa môn học: " + maMH);
        else System.out.println("Không tìm thấy môn học để xóa!");
    }

    @Override
    public void xemDanhSach() {
        if (danhSachMonHoc.isEmpty()) System.out.println("Danh sách môn học trống!");
        else danhSachMonHoc.forEach(Monhoc::hienThiThongTin);
    }

    public ArrayList<Monhoc> getDanhSachMonHoc() { return danhSachMonHoc; }
}
