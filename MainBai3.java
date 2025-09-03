package baitapngay3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainBai3 {
    public static void main(String[] args) {
        List<TaiKhoan> ds = new ArrayList<>();
        ds.add(new TaiKhoan("001", "Nguyen Van A", 5_000_000));
        ds.add(new TaiKhoan("002", "Tran Thi B", 12_000_000));
        ds.add(new TaiKhoan("003", "Le Van C", 8_500_000));

        TaiKhoan.hienThiLaiSuatHienTai();
        TaiKhoan.thayDoiLaiSuatNam(0.07); // 7%/năm
        TaiKhoan.hienThiLaiSuatHienTai();

        ds.get(0).napTien(2_000_000);
        ds.get(1).rutTien(3_000_000);
        ds.get(2).tinhLaiMotThang(); // plus interest for one month

        System.out.println("Danh sach tai khoan sau giao dich:");
        for (TaiKhoan tk : ds) {
            System.out.println(tk.hienThi());
        }

        String timSTK = "002";
        TaiKhoan timThay = timTheoSoTaiKhoan(ds, timSTK);
        System.out.println("Tim theo so tai khoan " + timSTK + ": " + (timThay != null ? timThay.hienThi() : "Khong thay"));

        Collections.sort(ds, Comparator.comparingDouble(TaiKhoan::getSoDu).reversed());
        System.out.println("\nSap xep giam dan theo so du:");
        for (TaiKhoan tk : ds) {
            System.out.println(tk.hienThi());
        }
    }

    private static TaiKhoan timTheoSoTaiKhoan(List<TaiKhoan> ds, String soTK) {
        for (TaiKhoan tk : ds) {
            if (tk.getSoTaiKhoan().equals(soTK)) return tk;
        }
        return null;
    }
}


