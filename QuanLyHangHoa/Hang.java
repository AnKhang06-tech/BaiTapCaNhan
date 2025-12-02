import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public abstract class Hang {

    protected static final Scanner sc = new Scanner(System.in);

    protected String maHang;
    protected String tenHang;
    protected String loaiHang;
    protected double donGia;
    protected int soLuongTon;
    protected Date ngayNhap;
    protected NhaCungCap nhaCungCap;
    protected String viTri;

    public String getMaHang() {
        return maHang;
    }

    public void setMaHang(String maHang) {
        this.maHang = maHang;
    }

    public String getTenHang() {
        return tenHang;
    }

    public void setTenHang(String tenHang) {
        this.tenHang = tenHang;
    }

    public String getLoaiHang() {
        return loaiHang;
    }

    public void setLoaiHang(String loaiHang) {
        this.loaiHang = loaiHang;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public int getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(int soLuongTon) {
        this.soLuongTon = soLuongTon;
    }

    public Date getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(Date ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public NhaCungCap getNhaCungCap() {
        return nhaCungCap;
    }

    public void setNhaCungCap(NhaCungCap nhaCungCap) {
        this.nhaCungCap = nhaCungCap;
    }

    public String getViTri() {
        return viTri;
    }

    public void setViTri(String viTri) {
        this.viTri = viTri;
    }

    public Hang() {}

    public Hang(String maHang, String tenHang, String loaiHang, double donGia, int soLuongTon,
                Date ngayNhap, NhaCungCap nhaCungCap, String viTri) {

        this.maHang = maHang;
        this.tenHang = tenHang;
        this.loaiHang = loaiHang;
        this.donGia = donGia;
        this.soLuongTon = soLuongTon;
        this.ngayNhap = ngayNhap;
        this.nhaCungCap = nhaCungCap;
        this.viTri = viTri;
    }

    public void nhap() {
        System.out.print("Nhap ma hang: ");
        maHang = sc.nextLine();

        System.out.print("Nhap ten hang: ");
        tenHang = sc.nextLine();

        System.out.print("Nhap loai hang: ");
        loaiHang = sc.nextLine();

        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap so luong ton: ");
        soLuongTon = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap vi tri: ");
        viTri = sc.nextLine();

        System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
        ngayNhap = nhapNgay();

        System.out.println("=== Nhap thong tin nha cung cap ===");
        nhaCungCap = new NhaCungCap();
        nhaCungCap.nhap();
    }

    protected Date nhapNgay() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);

        while (true) {
            try {
                return sdf.parse(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Sai dinh dang! Nhap lai (dd/MM/yyyy): ");
            }
        }
    }

    public void xuat() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("\n----- THONG TIN HANG -----");
        System.out.println("Ma hang: " + maHang);
        System.out.println("Ten hang: " + tenHang);
        System.out.println("Loai hang: " + loaiHang);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong ton: " + soLuongTon);
        System.out.println("Ngay nhap: " + sdf.format(ngayNhap));
        System.out.println("Vi tri: " + viTri);

        System.out.println("--- Nha cung cap ---");
        if (nhaCungCap != null) {
            nhaCungCap.xuat();
        } else {
            System.out.println("Chua co thong tin nha cung cap.");
        }
    }

    public abstract double tinhThanhTien();
}
