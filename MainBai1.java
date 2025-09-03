package baitapngay3;
public class MainBai1 {
    public static void main(String[] args) {
        HinhChuNhat h1 = new HinhChuNhat(5, 3);
        HinhChuNhat h2 = new HinhChuNhat(10.5, 4.2);
        HinhChuNhat h3 = new HinhChuNhat();
        h3.setChieuDai(7.0);
        h3.setChieuRong(2.5);

        HinhChuNhat[] ds = {h1, h2, h3};
        for (HinhChuNhat h : ds) {
            System.out.println(h.hienThi());
        }
    }
}


