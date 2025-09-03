package baitapngay3;
public class SinhVien {
    private String maSV;
    private String hoTen;
    private int tuoi;

    private static int tongSoSinhVien = 0;

    public SinhVien() {
        tongSoSinhVien++;
    }

    public SinhVien(String maSV, String hoTen, int tuoi) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        tongSoSinhVien++;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public String hienThi() {
        return String.format("SinhVien{ma='%s', hoTen='%s', tuoi=%d}", maSV, hoTen, tuoi);
    }

    public static int getTongSoSinhVien() {
        return tongSoSinhVien;
    }

    public static void hienThiTongSoSinhVien() {
        System.out.println("Tong so sinh vien: " + tongSoSinhVien);
    }
}


