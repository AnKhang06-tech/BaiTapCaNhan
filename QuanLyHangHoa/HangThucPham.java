import java.util.Date;
import java.text.SimpleDateFormat;

public class HangThucPham extends Hang {

    private Date ngaySanXuat;
    private Date hanSuDung;

    public Date getNgaySanXuat() {
        return ngaySanXuat;
    }

    public void setNgaySanXuat(Date ngaySanXuat) {
        this.ngaySanXuat = ngaySanXuat;
    }

    public Date getHanSuDung() {
        return hanSuDung;
    }

    public void setHanSuDung(Date hanSuDung) {
        this.hanSuDung = hanSuDung;
    }

    public HangThucPham() {
        this.loaiHang = "Thuc pham";
    }

    public HangThucPham(String maHang, String tenHang, double donGia, int soLuongTon,
                        Date ngayNhap, NhaCungCap nhaCungCap, String viTri,
                        Date ngaySanXuat, Date hanSuDung) {
        super(maHang, tenHang, "Thuc pham", donGia, soLuongTon, ngayNhap, nhaCungCap, viTri);
        this.ngaySanXuat = ngaySanXuat;
        this.hanSuDung = hanSuDung;
    }

    @Override
    public void nhap() {
        System.out.println("\n=== NHAP HANG THUC PHAM ===");
        super.nhap();
        this.loaiHang = "Thuc pham";

        System.out.print("Nhap ngay san xuat (dd/mm/yyyy): ");
        ngaySanXuat = nhapNgay();

        System.out.print("Nhap han su dung (dd/mm/yyyy): ");
        hanSuDung = nhapNgay();
    }

    @Override
    public void xuat() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        super.xuat();
        System.out.println("Ngay san xuat: " + sdf.format(ngaySanXuat));
        System.out.println("Han su dung: " + sdf.format(hanSuDung));
    }

    @Override
    public double tinhThanhTien() {
        Date today = new Date();

        if (today.after(hanSuDung)) {
            return donGia * soLuongTon * 0.5;
        }

        return donGia * soLuongTon;
    }
}
