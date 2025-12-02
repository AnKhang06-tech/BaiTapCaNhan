public class ChiTietHoaDon {
    private Hang hang;
    private int soLuongMua;

    public ChiTietHoaDon() {}

    public ChiTietHoaDon(Hang hang, int soLuongMua) {
        this.hang = hang;
        this.soLuongMua = soLuongMua;
    }

    public Hang getHang() { 
        return hang; 
    }
    public void setHang(Hang hang) { 
        this.hang = hang; 
    }

    public int getSoLuongMua() { 
        return soLuongMua; 
    }
    public void setSoLuongMua(int soLuongMua) { 
        this.soLuongMua = soLuongMua; 
    }

    public void nhap() {
        System.out.println("Chon loai hang:");
        System.out.println("1. Hang Dien Tu");
        System.out.println("2. Hang Thuc Pham");

        int choice;
        do {
            System.out.print("Lua chon: ");
            choice = Integer.parseInt(Hang.sc.nextLine());
        } while (choice < 1 || choice > 2);

        switch (choice) {
            case 1 -> hang = new HangDienTu();
            case 2 -> hang = new HangThucPham();
        }

        hang.nhap();

        System.out.print("Nhap so luong khach mua: ");
        soLuongMua = Integer.parseInt(Hang.sc.nextLine());
    }

    public void xuat() {
        hang.xuat();
        System.out.println("So luong khach mua: " + soLuongMua);
        System.out.println("Thanh tien: " + getThanhTien());
    }

    public double getThanhTien() {
        return hang.tinhThanhTien() * soLuongMua / hang.getSoLuongTon();
    }
}
