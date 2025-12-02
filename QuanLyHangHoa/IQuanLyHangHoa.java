public interface IQuanLyHangHoa {
    public void themHang(Hang h);
    public boolean xoaHang(String maHang);
    public Hang timHang(String maHang);
    public boolean capNhatSoLuong(String maHang, int soLuongMoi);
    public  void xuatTheoLoaiHang(String loai);
    public void hienThiTatCa();
}
