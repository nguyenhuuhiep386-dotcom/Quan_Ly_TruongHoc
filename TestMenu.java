package Quan_Ly_TruongHoc;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TestMenu {

    static QuanLyNguoi qlNguoi = new QuanLyNguoi();
    static QuanLyMonhoc qlMonHoc = new QuanLyMonhoc();
    static QuanLyLopHocPhan qlLopHP = new QuanLyLopHocPhan();
    static QuanLyDKLHP qlDKLHP = new QuanLyDKLHP();

    static Scanner sc = new Scanner(System.in);
    static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n===== MENU QUẢN LÝ TRƯỜNG HỌC =====");
            System.out.println("1. Quan ly Nguoi");
            System.out.println("2. Quan ly Monhoc");
            System.out.println("3. Quan ly LopHocPhan");
            System.out.println("4. Quan ly DangKyHocPhan");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1": menuQuanLyNguoi(); break;
                case "2": menuQuanLyMonHoc(); break;
                case "3": menuQuanLyLopHocPhan(); break;
                case "4": menuQuanLyDangKyHocPhan(); break;
                case "0":
                    running = false;
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại.");
            }
        }
    }

    // ====== MENU QUẢN LÝ NGƯỜI =======
    private static void menuQuanLyNguoi() {
        while (true) {
            System.out.println("\n--- Quản lý Người ---");
            System.out.println("1. Thêm Người");
            System.out.println("2. Xóa Người theo mã");
            System.out.println("3. Xem danh sách Người");
            System.out.println("0. Quay lại menu chính");
            System.out.print("Chọn: ");
            String ch = sc.nextLine();

            switch (ch) {
                case "1": themNguoi(); break;
                case "2": xoaNguoi(); break;
                case "3": qlNguoi.xemDanhSach(); break;
                case "0": return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void themNguoi() {
        try {
            System.out.print("Loại người (1=Giảng viên, 2=Quản trị, 3=Sinh viên): ");
            String loai = sc.nextLine();

            System.out.print("Mã số: ");
            String maSo = sc.nextLine();
            System.out.print("Họ tên: ");
            String hoTen = sc.nextLine();
            System.out.print("Ngày sinh (dd/MM/yyyy): ");
            Date ngaySinh = sdf.parse(sc.nextLine());
            System.out.print("Giới tính: ");
            String gioiTinh = sc.nextLine();
            System.out.print("Địa chỉ: ");
            String diaChi = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Số điện thoại: ");
            String sdt = sc.nextLine();

            switch (loai) {
                case "1": // Giảng viên
                    System.out.print("Mã GV: ");
                    String maGV = sc.nextLine();
                    System.out.print("Trình độ: ");
                    String trinhDo = sc.nextLine();
                    System.out.print("Chuyên ngành: ");
                    String chuyenNganh = sc.nextLine();
                    System.out.print("Phòng ban: ");
                    String phongBan = sc.nextLine();

                    GiangVien gv = new GiangVien(maSo, hoTen, ngaySinh, gioiTinh, diaChi, email, sdt,
                            maGV, trinhDo, chuyenNganh, phongBan);
                    qlNguoi.them(gv);
                    System.out.println("Thêm Giảng viên thành công!");
                    break;

                case "2": // Quản trị
                    System.out.print("Mã QT: ");
                    String maQT = sc.nextLine();
                    System.out.print("Chức vụ: ");
                    String chucVu = sc.nextLine();
                    Quantri qt = new Quantri(maSo, hoTen, ngaySinh, gioiTinh, diaChi, email, sdt, maQT, chucVu);
                    qlNguoi.them(qt);
                    System.out.println("Thêm Quản trị thành công!");
                    break;

                case "3": // Sinh viên
                    System.out.print("Mã SV: ");
                    String maSV = sc.nextLine();
                    System.out.print("Ngày vào trường (dd/MM/yyyy): ");
                    Date ngayVaoTruong = sdf.parse(sc.nextLine());
                    System.out.print("Chuyên ngành: ");
                    String chuyennganh = sc.nextLine();
                    System.out.print("Điểm trung bình: ");
                    double diemTB = Double.parseDouble(sc.nextLine());

                    SinhVien sv = new SinhVien(maSo, hoTen, ngaySinh, gioiTinh, diaChi, email, sdt,
                            maSV, ngayVaoTruong, chuyennganh, diemTB);
                    qlNguoi.them(sv);
                    System.out.println("Thêm Sinh viên thành công!");
                    break;

                default:
                    System.out.println("Loại người không hợp lệ!");
            }
        } catch (ParseException e) {
            System.out.println("Ngày tháng không đúng định dạng!");
        } catch (Exception e) {
            System.out.println("Lỗi khi thêm người: " + e.getMessage());
        }
    }

    private static void xoaNguoi() {
        System.out.print("Nhập mã số Người cần xóa: ");
        String ma = sc.nextLine();
        qlNguoi.xoa(ma);
        System.out.println("Xóa nếu có mã " + ma);
    }

    // ====== MENU QUẢN LÝ MÔN HỌC =======
    private static void menuQuanLyMonHoc() {
        while (true) {
            System.out.println("\n--- Quản lý Môn học ---");
            System.out.println("1. Thêm Môn học");
            System.out.println("2. Cập nhật Môn học");
            System.out.println("3. Xóa Môn học");
            System.out.println("4. Xem danh sách Môn học");
            System.out.println("0. Quay lại menu chính");
            System.out.print("Chọn: ");

            String ch = sc.nextLine();

            switch (ch) {
                case "1": themMonHoc(); break;
                case "2": capNhatMonHoc(); break;
                case "3": xoaMonHoc(); break;
                case "4": qlMonHoc.xemDanhSach(); break;
                case "0": return;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void themMonHoc() {
        try {
            System.out.print("Mã môn học: ");
            String maMH = sc.nextLine();
            System.out.print("Tên môn học: ");
            String tenMH = sc.nextLine();
            System.out.print("Số tín chỉ: ");
            int soTC = Integer.parseInt(sc.nextLine());

            Monhoc mh = new Monhoc(maMH, tenMH, soTC);
            qlMonHoc.them(mh);
            System.out.println("Thêm môn học thành công!");
        } catch (Exception e) {
            System.out.println("Lỗi khi thêm môn học: " + e.getMessage());
        }
    }

    private static void capNhatMonHoc() {
        try {
            System.out.print("Mã môn học cần cập nhật: ");
            String maMH = sc.nextLine();
            System.out.print("Tên môn học mới: ");
            String tenMH = sc.nextLine();
            System.out.print("Số tín chỉ mới: ");
            int soTC = Integer.parseInt(sc.nextLine());

            Monhoc mh = new Monhoc(maMH, tenMH, soTC);
            qlMonHoc.capNhat(mh);
        } catch (Exception e) {
            System.out.println("Lỗi khi cập nhật môn học: " + e.getMessage());
        }
    }

    private static void xoaMonHoc() {
        System.out.print("Mã môn học cần xóa: ");
        String maMH = sc.nextLine();
        qlMonHoc.xoa(maMH);
    }

    // ====== MENU QUẢN LÝ LỚP HỌC PHẦN =======
    private static void menuQuanLyLopHocPhan() {
        while (true) {
            System.out.println("\n--- Quản lý Lớp học phần ---");
            System.out.println("1. Thêm Lớp học phần");
            System.out.println("2. Tìm Lớp học phần theo mã");
            System.out.println("3. Xem danh sách Lớp học phần (chưa có)");
            System.out.println("0. Quay lại menu chính");
            System.out.print("Chọn: ");

            String ch = sc.nextLine();
            switch (ch) {
                case "1": themLopHocPhan(); break;
                case "2": timLopHocPhan(); break;
                case "3": System.out.println("Chức năng xem danh sách Lớp học phần chưa được cài đặt."); break;
                case "0": return;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void themLopHocPhan() {
        try {
            System.out.print("Mã Lớp học phần: ");
            String maLHP = sc.nextLine();
            System.out.print("Học kỳ: ");
            int hocKy = Integer.parseInt(sc.nextLine());
            System.out.print("Số lượng: ");
            int soLuong = Integer.parseInt(sc.nextLine());
            System.out.print("Phòng học: ");
            String phongHoc = sc.nextLine();

            LopHocPhan lhp = new LopHocPhan(maLHP, hocKy, soLuong, phongHoc);
            qlLopHP.themLopHocPhan(lhp);
            System.out.println("Thêm lớp học phần thành công!");
        } catch (Exception e) {
            System.out.println("Lỗi khi thêm lớp học phần: " + e.getMessage());
        }
    }

    private static void timLopHocPhan() {
        System.out.print("Nhập mã lớp học phần cần tìm: ");
        String maLHP = sc.nextLine();
        LopHocPhan lhp = qlLopHP.timLopHocPhan(maLHP);
        if (lhp != null) {
            System.out.println("Tìm thấy lớp học phần:");
            System.out.println("Mã: " + lhp.getMaLHP());
            System.out.println("Học kỳ: " + lhp.getHocKy());
            System.out.println("Số lượng: " + lhp.getSoLuong());
            System.out.println("Phòng học: " + lhp.getPhongHoc());
        } else {
            System.out.println("Không tìm thấy lớp học phần với mã " + maLHP);
        }
    }

    // ====== MENU QUẢN LÝ ĐĂNG KÝ HỌC PHẦN =======
    private static void menuQuanLyDangKyHocPhan() {
        while (true) {
            System.out.println("\n--- Quản lý Đăng ký học phần ---");
            System.out.println("1. Thêm đăng ký học phần");
            System.out.println("2. Xem danh sách đăng ký học phần");
            System.out.println("0. Quay lại menu chính");
            System.out.print("Chọn: ");

            String ch = sc.nextLine();
            switch (ch) {
                case "1": themDangKyHocPhan(); break;
                case "2": xemDanhSachDangKy(); break;
                case "0": return;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void themDangKyHocPhan() {
        try {
            System.out.print("Mã đăng ký: ");
            String maDK = sc.nextLine();
            System.out.print("Ngày đăng ký (dd/MM/yyyy): ");
            Date ngayDK = sdf.parse(sc.nextLine());
            System.out.print("Trạng thái: ");
            String trangThai = sc.nextLine();

            DangKyHocPhan dk = new DangKyHocPhan(maDK, ngayDK, trangThai);
            qlDKLHP.them(dk);
            System.out.println("Thêm đăng ký học phần thành công!");
        } catch (ParseException e) {
            System.out.println("Ngày không đúng định dạng!");
        } catch (Exception e) {
            System.out.println("Lỗi khi thêm đăng ký học phần: " + e.getMessage());
        }
    }

    private static void xemDanhSachDangKy() {
        qlDKLHP.xemDanhSach();
    }
}
