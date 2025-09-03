package baitapngay3;
public class MainBai2 {
    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien("SV001", "Nguyen Van A", 20);
        SinhVien sv2 = new SinhVien("SV002", "Tran Thi B", 21);
        SinhVien sv3 = new SinhVien();
        sv3.setMaSV("SV003");
        sv3.setHoTen("Le Van C");
        sv3.setTuoi(19);

        SinhVien[] ds = {sv1, sv2, sv3};
        for (SinhVien sv : ds) {
            System.out.println(sv.hienThi());
        }

        SinhVien.hienThiTongSoSinhVien();
    }
}


