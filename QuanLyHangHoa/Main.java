public class Main {
    public static void main(String[] args) {
        QuanLyHangHoa ql = new QuanLyHangHoa();

        // Nếu muốn đọc dữ liệu cũ từ file khi mở chương trình:
        ql.ReadData();

        // Chạy menu
        ql.menu();

        // Khi thoát menu, lưu dữ liệu
        ql.WriteData();

        System.out.println("Chuong trinh ket thuc. Cam on!");
    }
}
