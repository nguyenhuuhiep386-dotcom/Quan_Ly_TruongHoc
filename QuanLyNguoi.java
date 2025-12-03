package Quan_Ly_TruongHoc;

import java.util.ArrayList;

public class QuanLyNguoi implements IQuanLy<Nguoi> {

    private ArrayList<Nguoi> danhSachNguoi = new ArrayList<>();

    @Override
    public void them(Nguoi obj) {
        if (obj != null) danhSachNguoi.add(obj);
    }

    @Override
    public void capNhat(Nguoi obj) {
        for (int i = 0; i < danhSachNguoi.size(); i++) {
            if (danhSachNguoi.get(i).getMaSO().equals(obj.getMaSO())) {
                danhSachNguoi.set(i, obj);
                System.out.println("Cập nhật thành công: " + obj.getMaSO());
                return;
            }
        }
        System.out.println("Không tìm thấy đối tượng để cập nhật!");
    }

    @Override
    public void xoa(String ma) {
        boolean removed = danhSachNguoi.removeIf(n -> n.getMaSO().equals(ma));
        if (removed) System.out.println("Đã xóa: " + ma);
        else System.out.println("Không tìm thấy đối tượng để xóa!");
    }

    @Override
    public void xemDanhSach() {
        if (danhSachNguoi.isEmpty()) {
            System.out.println("Danh sách người trống!");
        } else {
            danhSachNguoi.forEach(Nguoi::hienThiThongTin);
        }
    }

    public ArrayList<Nguoi> getDanhSachNguoi() {
        return danhSachNguoi;
    }
}
