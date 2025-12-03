package Quan_Ly_TruongHoc;

import java.util.List;

public interface IQuanLy<T> {
    void them(T obj);
    void capNhat(T obj);
    void xoa(String id);
    void xemDanhSach();
}
