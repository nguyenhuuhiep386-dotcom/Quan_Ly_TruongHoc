package Quan_Ly_TruongHoc;

import java.util.ArrayList;

public class QuanLyDKLHP implements IQuanLy<DangKyHocPhan> {

    private ArrayList<DangKyHocPhan> danhSachDK = new ArrayList<>();

    @Override
    public void them(DangKyHocPhan obj) {
        if (obj != null) danhSachDK.add(obj);
    }

    @Override
    public void capNhat(DangKyHocPhan obj) {
        for (int i = 0; i < danhSachDK.size(); i++) {
            if (danhSachDK.get(i).getMaDK().equals(obj.getMaDK())) {
                danhSachDK.set(i, obj);
                System.out.println("Cập nhật đăng ký thành công: " + obj.getMaDK());
                return;
            }
        }
        System.out.println("Không tìm thấy đăng ký để cập nhật!");
    }

    @Override
    public void xoa(String id) {
        boolean removed = danhSachDK.removeIf(dk -> dk.getMaDK().equals(id));
        if (removed) System.out.println("Đã xóa đăng ký: " + id);
        else System.out.println("Không tìm thấy đăng ký để xóa!");
    }

    @Override
    public void xemDanhSach() {
        if (danhSachDK.isEmpty()) System.out.println("Danh sách đăng ký trống!");
        else danhSachDK.forEach(dk -> System.out.println(dk.getMaDK() + " - " + dk.getTrangThai()));
    }

    public ArrayList<DangKyHocPhan> getDanhSachDK() { return danhSachDK; }
}
