import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class QuanLyHangHoa implements IKiemTraHang, IQuanLyHangHoa, IReadWrite {

    private List<Hang> dsHang;
    private List<KhachHang> dsKhachHang;
    private List<HoaDon> dsHoaDon;
    private static final Scanner sc = new Scanner(System.in);

    public QuanLyHangHoa() {
        dsHang = new ArrayList<>();
        dsKhachHang = new ArrayList<>();
        dsHoaDon = new ArrayList<>();
    }

    // ====================== IQuanLyHangHoa ======================
    @Override
    public void themHang(Hang h) {
        dsHang.add(h);
        System.out.println("Da them hang thanh cong!");
    }

    @Override
    public boolean xoaHang(String maHang) {
        Hang h = timHang(maHang);
        if (h != null) {
            dsHang.remove(h);
            System.out.println("Da xoa hang!");
            return true;
        }
        return false;
    }

    @Override
    public Hang timHang(String maHang) {
        for (Hang h : dsHang) {
            if (h.getMaHang().equalsIgnoreCase(maHang)) {
                return h;
            }
        }
        return null;
    }

    @Override
    public boolean capNhatSoLuong(String maHang, int soLuongMoi) {
        Hang h = timHang(maHang);
        if (h != null) {
            h.setSoLuongTon(soLuongMoi);
            System.out.println("Cap nhat so luong thanh cong!");
            return true;
        }
        return false;
    }

    @Override
    public void xuatTheoLoaiHang(String loai) {
        System.out.println("=== DANH SACH HANG THEO LOAI: " + loai + " ===");
        for (Hang h : dsHang) {
            if (h.getLoaiHang().equalsIgnoreCase(loai)) {
                h.xuat();
                System.out.println("---------------------");
            }
        }
    }

    @Override
    public void hienThiTatCa() {
        System.out.println("=== TOAN BO DANH SACH HANG ===");
        for (Hang h : dsHang) {
            h.xuat();
            System.out.println("---------------------");
        }
    }

    // ====================== IKiemTraHang ======================
    @Override
    public boolean kiemTraTonKho(int soLuongToiThieu) {
        for (Hang h : dsHang) {
            if (h.getSoLuongTon() < soLuongToiThieu) return false;
        }
        return true;
    }

    @Override
    public Hang timViTri(String viTri) {
        for (Hang h : dsHang) {
            if (h.getViTri().equalsIgnoreCase(viTri)) return h;
        }
        return null;
    }

    @Override
    public void capNhatViTri(String maHang, String viTriMoi) {
        Hang h = timHang(maHang);
        if (h != null) {
            h.setViTri(viTriMoi);
            System.out.println("Cap nhat vi tri thanh cong!");
        } else {
            System.out.println("Khong tim thay hang!");
        }
    }

    // ====================== IReadWrite ======================
    @Override
    public void ReadData() {
        File file = new File(FileName);
        if (!file.exists()) {
            System.out.println("Chua co file du lieu!");
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            dsHang = (List<Hang>) ois.readObject();
            dsKhachHang = (List<KhachHang>) ois.readObject();
            dsHoaDon = (List<HoaDon>) ois.readObject();
            System.out.println("Doc du lieu thanh cong!");
        } catch (Exception e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
    }

    @Override
    public void WriteData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FileName))) {
            oos.writeObject(dsHang);
            oos.writeObject(dsKhachHang);
            oos.writeObject(dsHoaDon);
            System.out.println("Ghi du lieu thanh cong!");
        } catch (Exception e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }

    // ====================== Tao Hoa Don ======================
    public void taoHoaDon() {
        System.out.println("\n=== TAO HOA DON ===");
        System.out.print("Nhap ma hoa don: ");
        String maHD = sc.nextLine();

        // Chon khach hang
        KhachHang kh;
        System.out.print("Nhap ma khach hang (neu moi thi de trong): ");
        String maKH = sc.nextLine();
        kh = null;
        if (!maKH.isEmpty()) {
            for (KhachHang k : dsKhachHang) {
                if (k.getMaKH().equalsIgnoreCase(maKH)) {
                    kh = k;
                    break;
                }
            }
        }
        if (kh == null) {
            kh = new KhachHang();
            kh.nhap();
            dsKhachHang.add(kh);
        }

        HoaDon hd = new HoaDon(maHD, kh, new Date());

        while (true) {
            System.out.print("Nhap ma hang mua (0 de ket thuc): ");
            String maHang = sc.nextLine();
            if (maHang.equals("0")) break;

            Hang h = timHang(maHang);
            if (h == null) {
                System.out.println("Khong tim thay hang!");
                continue;
            }

            System.out.print("Nhap so luong: ");
            int sl = Integer.parseInt(sc.nextLine());
            if (sl > h.getSoLuongTon()) {
                System.out.println("So luong lon hon ton kho! Dat toi da: " + h.getSoLuongTon());
                sl = h.getSoLuongTon();
            }

            h.setSoLuongTon(h.getSoLuongTon() - sl);
            hd.themChiTiet(new ChiTietHoaDon(h, sl));
        }

        dsHoaDon.add(hd);
        System.out.println("Tao hoa don thanh cong!");
        hd.xuat();
    }

    // ====================== Menu ======================
    public void menu() {
        int choice;
        do {
            System.out.println("\n=== QUAN LY HANG HOA ===");
            System.out.println("1. Them hang");
            System.out.println("2. Xoa hang");
            System.out.println("3. Tim hang");
            System.out.println("4. Cap nhat so luong");
            System.out.println("5. Xuat hang theo loai");
            System.out.println("6. Hien thi tat ca hang");
            System.out.println("7. Kiem tra ton kho");
            System.out.println("8. Tim hang theo vi tri");
            System.out.println("9. Cap nhat vi tri");
            System.out.println("10. Tao hoa don");
            System.out.println("11. Doc du lieu");
            System.out.println("12. Ghi du lieu");
            System.out.println("0. Thoat");
            System.out.print("Lua chon: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Chon loai hang:");
                    System.out.println("1. Hang Dien Tu");
                    System.out.println("2. Hang Thuc Pham");
                    int loai = Integer.parseInt(sc.nextLine());
                    Hang h = null;
                    if (loai == 1) h = new HangDienTu();
                    else if (loai == 2) h = new HangThucPham();
                    if (h != null) h.nhap();
                    themHang(h);
                }
                case 2 -> {
                    System.out.print("Nhap ma hang can xoa: ");
                    String ma = sc.nextLine();
                    xoaHang(ma);
                }
                case 3 -> {
                    System.out.print("Nhap ma hang can tim: ");
                    String ma = sc.nextLine();
                    Hang h = timHang(ma);
                    if (h != null) h.xuat();
                    else System.out.println("Khong tim thay hang!");
                }
                case 4 -> {
                    System.out.print("Nhap ma hang: ");
                    String ma = sc.nextLine();
                    System.out.print("Nhap so luong moi: ");
                    int sl = Integer.parseInt(sc.nextLine());
                    capNhatSoLuong(ma, sl);
                }
                case 5 -> {
                    System.out.print("Nhap loai hang: ");
                    String loai = sc.nextLine();
                    xuatTheoLoaiHang(loai);
                }
                case 6 -> hienThiTatCa();
                case 7 -> {
                    System.out.print("Nhap so luong toi thieu: ");
                    int sl = Integer.parseInt(sc.nextLine());
                    if (kiemTraTonKho(sl))
                        System.out.println("Kho con du hang!");
                    else
                        System.out.println("Kho khong du hang!");
                }
                case 8 -> {
                    System.out.print("Nhap vi tri can tim: ");
                    String vt = sc.nextLine();
                    Hang h = timViTri(vt);
                    if (h != null) h.xuat();
                    else System.out.println("Khong tim thay hang!");
                }
                case 9 -> {
                    System.out.print("Nhap ma hang: ");
                    String ma = sc.nextLine();
                    System.out.print("Nhap vi tri moi: ");
                    String vt = sc.nextLine();
                    capNhatViTri(ma, vt);
                }
                case 10 -> taoHoaDon();
                case 11 -> ReadData();
                case 12 -> WriteData();
                case 0 -> System.out.println("Thoat chuong trinh!");
                default -> System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 0);
    }
}
