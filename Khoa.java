package Lab5;

import java.util.Comparator;
import java.util.List;

// 1. Định nghĩa lớp SinhVien (Không được lồng trong Khoa, bỏ chữ public để chung 1 file)
class SinhVien {
    private String ten;
    private double diem;

    public SinhVien(String ten, double diem) {
        this.ten = ten;
        this.diem = diem;
    }

    public String getTen() { return ten; }
    public double getDiem() { return diem; }
}

// 2. Lớp chính của file (Bắt buộc trùng tên file: Khoa.java)
public class Khoa {
    // Thêm các thuộc tính mà bạn còn thiếu
    private String loai;
    private List<SinhVien> danhSachSV;

    // Hàm khởi tạo (Constructor) thực tế để lưu dữ liệu chứ không để TODO
    public Khoa(String loai, List<SinhVien> danhSachSV) {
        this.loai = loai;
        this.danhSachSV = danhSachSV;
    }

    // Thêm các hàm GET để đoạn Stream bên dưới chạy được
    public String getLoai() { return loai; }
    public List<SinhVien> getDanhSachSV() { return danhSachSV; }
}

// 3. Lớp chạy chương trình (Bỏ chữ public để viết chung vào file Khoa.java)
class Main {
    public static void main(String[] args) {
        // Tạo dữ liệu giả lập để chạy thử (Lúc này SinhVien đã độc lập nên tạo rất dễ dàng)
        List<SinhVien> svKhoa1 = List.of(new SinhVien("An", 8.5), new SinhVien("Bình", 7.0));
        List<SinhVien> svKhoa2 = List.of(new SinhVien("Dũng", 9.0), new SinhVien("Cường", 6.5));
        
        List<Khoa> danhSachKhoa = List.of(
            new Khoa("Kỹ thuật", svKhoa1),
            new Khoa("Kỹ thuật", svKhoa2), 
            new Khoa("Kinh tế", List.of(new SinhVien("Lan", 9.5)))
        );

        // Đoạn code Stream chuẩn chỉnh của bạn chạy mượt mà:
        danhSachKhoa.stream()
            .filter(k -> k.getLoai().equals("Kỹ thuật"))
            .flatMap(k -> k.getDanhSachSV().stream())
            .filter(sv -> sv.getDiem() > 8.0)
            .sorted(Comparator.comparing(SinhVien::getTen))
            .map(SinhVien::getTen)
            .forEach(System.out::println); 
    }
}

