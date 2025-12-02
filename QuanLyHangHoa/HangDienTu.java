import java.util.Date;

public class HangDienTu extends Hang {

    private String thoiGianBaoHanh;
    private double congSuat;

    public String getThoiGianBaoHanh() {
        return thoiGianBaoHanh;
    }

    public void setThoiGianBaoHanh(String thoiGianBaoHanh) {
        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }

    public double getCongSuat() {
        return congSuat;
    }

    public void setCongSuat(double congSuat) {
        this.congSuat = congSuat;
    }

    public HangDienTu() {
        this.loaiHang = "Dien tu";
    }

    public HangDienTu(String maHang, String tenHang, double donGia, int soLuongTon,
                      Date ngayNhap, NhaCungCap nhaCungCap, String viTri,
                      String thoiGianBaoHanh, double congSuat) {
        super(maHang, tenHang, "Dien tu", donGia, soLuongTon, ngayNhap, nhaCungCap, viTri);
        this.thoiGianBaoHanh = thoiGianBaoHanh;
        this.congSuat = congSuat;
    }

    @Override
    public void nhap() {
        System.out.println("\n=== NHAP HANG DIEN TU ===");
        super.nhap();
        this.loaiHang = "Dien tu";

        System.out.print("Nhap thoi gian bao hanh: ");
        thoiGianBaoHanh = sc.nextLine();

        System.out.print("Nhap cong suat (W): ");
        congSuat = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Thoi gian bao hanh: " + thoiGianBaoHanh);
        System.out.println("Cong suat: " + congSuat + " W");
    }

    @Override
    public double tinhThanhTien() {
        return donGia * soLuongTon * (1 + congSuat / 1000);
    }
}
