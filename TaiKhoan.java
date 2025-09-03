package baitapngay3;
import java.util.Objects;

public class TaiKhoan {
    private String soTaiKhoan;
    private String tenChuTaiKhoan;
    private double soDu;

    private static double laiSuatNam = 0.06; // 6%/năm mặc định

    public TaiKhoan(String soTaiKhoan, String tenChuTaiKhoan, double soDuBanDau) {
        this.soTaiKhoan = soTaiKhoan;
        this.tenChuTaiKhoan = tenChuTaiKhoan;
        this.soDu = soDuBanDau;
    }

    public String getSoTaiKhoan() {
        return soTaiKhoan;
    }

    public String getTenChuTaiKhoan() {
        return tenChuTaiKhoan;
    }

    public double getSoDu() {
        return soDu;
    }

    public void napTien(double soTien) {
        if (soTien <= 0) return;
        soDu += soTien;
    }

    public boolean rutTien(double soTien) {
        if (soTien <= 0) return false;
        if (soTien > soDu) return false;
        soDu -= soTien;
        return true;
    }

    public double tinhLaiMotThang() {
        double laiThang = soDu * (laiSuatNam / 12.0);
        soDu += laiThang;
        return laiThang;
    }

    public String hienThi() {
        return String.format("TaiKhoan{stk='%s', ten='%s', soDu=%.2f}", soTaiKhoan, tenChuTaiKhoan, soDu);
    }

    public static double getLaiSuatNam() {
        return laiSuatNam;
    }

    public static void thayDoiLaiSuatNam(double laiSuatMoi) {
        if (laiSuatMoi >= 0) {
            laiSuatNam = laiSuatMoi;
        }
    }

    public static void hienThiLaiSuatHienTai() {
        System.out.printf("Lai suat nam hien tai: %.2f%%%n", laiSuatNam * 100);
    }
}


