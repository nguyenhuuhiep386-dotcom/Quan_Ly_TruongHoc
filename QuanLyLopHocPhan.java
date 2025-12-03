package Quan_Ly_TruongHoc;

import java.util.ArrayList;

public class QuanLyLopHocPhan {

    private ArrayList<LopHocPhan> dsLHP = new ArrayList<>();

    public void themLopHocPhan(LopHocPhan lhp) {
        if (lhp != null) dsLHP.add(lhp);
    }

    public LopHocPhan timLopHocPhan(String maLHP) {
        for (LopHocPhan l : dsLHP) {
            if (l.getMaLHP().equals(maLHP)) return l;
        }
        return null;
    }

    public ArrayList<LopHocPhan> getDsLHP() { return dsLHP; }
}
