import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class HoaDon {

    protected static final Scanner sc = new Scanner(System.in);

    private String maHoaDon;
    private KhachHang khachHang;
    private Date ngayLap;
    private ArrayList<ChiTietHoaDon> dsChiTiet;
    private double tongTien;

    public HoaDon() {
        dsChiTiet = new ArrayList<>();
    }

    public HoaDon(String maHoaDon, KhachHang khachHang, Date ngayLap) {
        this.maHoaDon = maHoaDon;
        this.khachHang = khachHang;
        this.ngayLap = ngayLap;
        dsChiTiet = new ArrayList<>();
    }

    public String getMaHoaDon() {
        return maHoaDon; 
    }
    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon; 
    }

    public KhachHang getKhachHang() {
        return khachHang; 
    }
    public void setKhachHang(KhachHang khachHang) { 
        this.khachHang = khachHang; 
    }

    public Date getNgayLap() { 
        return ngayLap; 
    }
    public void setNgayLap(Date ngayLap) { 
        this.ngayLap = ngayLap; 
    }

    public ArrayList<ChiTietHoaDon> getDsChiTiet() { 
        return dsChiTiet; 
    }
    public void setDsChiTiet(ArrayList<ChiTietHoaDon> dsChiTiet) { 
        this.dsChiTiet = dsChiTiet; 
    }

    public double getTongTien() { 
        return tongTien; 
    }

    public void nhap() {
        System.out.println("\n=== NHAP HOA DON ===");

        System.out.print("Nhap ma hoa don: ");
        maHoaDon = sc.nextLine();

        System.out.println("=== Nhap thong tin khach hang ===");
        khachHang = new KhachHang();
        khachHang.nhap();

        ngayLap = new Date();

        System.out.print("Nhap so luong mat hang: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Chi tiet " + (i + 1) + " ---");
            ChiTietHoaDon ct = new ChiTietHoaDon();
            ct.nhap();
            dsChiTiet.add(ct);
        }

        tinhTongTien();
    }

    public void xuat() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("\n===== HOA DON =====");
        System.out.println("Ma hoa don: " + maHoaDon);
        System.out.println("Ngay lap: " + sdf.format(ngayLap));

        System.out.println("\n--- Thong tin khach hang ---");
        khachHang.xuat();

        System.out.println("\n--- Chi tiet hoa don ---");
        for (ChiTietHoaDon ct : dsChiTiet) {
            ct.xuat();
            System.out.println("---------------------");
        }

        System.out.println("TONG TIEN: " + tongTien);
    }

    public void themChiTiet(ChiTietHoaDon ct) {
        if (dsChiTiet == null) dsChiTiet = new ArrayList<>();
        dsChiTiet.add(ct);
        tinhTongTien();
    }

    private void tinhTongTien() {
        tongTien = 0;
        for (ChiTietHoaDon ct : dsChiTiet) {
            tongTien += ct.getThanhTien();
        }
    }
}
