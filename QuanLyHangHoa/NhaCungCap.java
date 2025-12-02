import java.util.Scanner;

public class NhaCungCap {

    protected static final Scanner sc = new Scanner(System.in);

    private String maNCC;
    private String tenNCC;
    private String diaChiNCC;
    private String sdtNCC;

    public String getMaNCC() {
        return maNCC;
    }

    public void setMaNCC(String maNCC) {
        this.maNCC = maNCC;
    }

    public String getTenNCC() {
        return tenNCC;
    }

    public void setTenNCC(String tenNCC) {
        this.tenNCC = tenNCC;
    }

    public String getDiaChiNCC() {
        return diaChiNCC;
    }

    public void setDiaChiNCC(String diaChiNCC) {
        this.diaChiNCC = diaChiNCC;
    }

    public String getSdtNCC() {
        return sdtNCC;
    }

    public void setSdtNCC(String sdtNCC) {
        this.sdtNCC = sdtNCC;
    }

    public NhaCungCap() {}

    public NhaCungCap(String maNCC, String tenNCC, String diaChiNCC, String sdtNCC) {
        this.maNCC = maNCC;
        this.tenNCC = tenNCC;
        this.diaChiNCC = diaChiNCC;
        this.sdtNCC = sdtNCC;
    }

    public void nhap() {
        System.out.print("Nhap ma NCC: ");
        maNCC = sc.nextLine();

        System.out.print("Nhap ten NCC: ");
        tenNCC = sc.nextLine();

        System.out.print("Nhap dia chi NCC: ");
        diaChiNCC = sc.nextLine();

        System.out.print("Nhap so dien thoai NCC: ");
        sdtNCC = sc.nextLine();
    }

    public void xuat() {
        System.out.println("Ma NCC: " + maNCC);
        System.out.println("Ten NCC: " + tenNCC);
        System.out.println("Dia chi: " + diaChiNCC);
        System.out.println("SDT: " + sdtNCC);
    }

    @Override
    public String toString() {
        return maNCC + " - " + tenNCC + " - " + diaChiNCC + " - " + sdtNCC;
    }
}
