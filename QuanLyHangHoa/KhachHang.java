import java.util.Scanner;

public class KhachHang {
    protected static final Scanner sc = new Scanner(System.in);

    private String maKH;
    private String tenKH;
    private String diaChiKH;
    private String sdtKH;

    public KhachHang() {}

    public KhachHang(String maKH, String tenKH, String diaChiKH, String sdtKH) {
        this.maKH = maKH;
        this.tenKH = tenKH;
        this.diaChiKH = diaChiKH;
        this.sdtKH = sdtKH;
    }

    public String getMaKH() {
        return maKH; 
    }
    public void setMaKH(String maKH) { 
        this.maKH = maKH; 
    }

    public String getTenKH() { 
        return tenKH; 
    }
    public void setTenKH(String tenKH) { 
        this.tenKH = tenKH; 
    }

    public String getDiaChiKH() { 
        return diaChiKH; 
    }
    public void setDiaChiKH(String diaChiKH) { 
        this.diaChiKH = diaChiKH; 
    }

    public String getSdtKH() { 
        return sdtKH; 
    }
    public void setSdtKH(String sdtKH) { 
        this.sdtKH = sdtKH; 
    }

    public void nhap() {
        System.out.print("Nhap ma khach hang: ");
        maKH = sc.nextLine();

        System.out.print("Nhap ten khach hang: ");
        tenKH = sc.nextLine();

        System.out.print("Nhap dia chi khach hang: ");
        diaChiKH = sc.nextLine();

        System.out.print("Nhap so dien thoai khach hang: ");
        sdtKH = sc.nextLine();
    }

    public void xuat() {
        System.out.println("Ma KH: " + maKH);
        System.out.println("Ten KH: " + tenKH);
        System.out.println("Dia chi: " + diaChiKH);
        System.out.println("SDT: " + sdtKH);
    }

    @Override
    public String toString() {
        return maKH + " - " + tenKH + " - " + diaChiKH + " - " + sdtKH;
    }
}
